package mila.test_deskovky;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.*;
import java.util.ArrayList;

@RestController
public class AppController {

/*
http://localhost:8080/games
http://localhost:8080/games?name=Lesn%C3%AD&maxPrice=500
http://localhost:8080/games?category=Rodinn%C3%A1&maxPlaytime=45&page=2
*/

    @GetMapping("/games")
    public PageInfo getGames(
            @RequestParam(required = false) Integer ID,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer minPlaytime,
            @RequestParam(required = false) Integer maxPlaytime,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @RequestParam(required = false) String publisher,
            @RequestParam(required = false) Integer year,
            @RequestParam(defaultValue = "1") int page
    ) throws SQLException {

        Connection connection = DriverManager.getConnection(
                "jdbc:mariadb://localhost:3306/deskovky?sslMode=DISABLED&allowPublicKeyRetrieval=true",
                "root", ""
        );

        String sql = "SELECT id, nazev, kategorie, delka_min, vek_od, cena_kc, vydavatel, rok_vydani FROM hry WHERE 1=1";
        String countSql = "SELECT COUNT(*) FROM hry WHERE 1=1";
        ArrayList<Object> params = new ArrayList<>();

        if (ID != null) {
            sql += " AND id = ?";
            countSql += " AND id = ?";
            params.add(ID);
        }
        if (name != null && !name.isEmpty()) {
            sql += " AND nazev LIKE ?";
            countSql += " AND nazev LIKE ?";
            params.add("%" + name + "%");
        }
        if (category != null && !category.isEmpty()) {
            sql += " AND kategorie LIKE ?";
            countSql += " AND kategorie LIKE ?";
            params.add("%" + category + "%");
        }
        if (minPlaytime != null) {
            sql += " AND delka_min >= ?";
            countSql += " AND delka_min >= ?";
            params.add(minPlaytime);
        }
        if (maxPlaytime != null) {
            sql += " AND delka_min <= ?";
            countSql += " AND delka_min <= ?";
            params.add(maxPlaytime);
        }
        if (minAge != null) {
            sql += " AND vek_od >= ?";
            countSql += " AND vek_od >= ?";
            params.add(minAge);
        }
        if (maxAge != null) {
            sql += " AND vek_od <= ?";
            countSql += " AND vek_od <= ?";
            params.add(maxAge);
        }
        if (minPrice != null) {
            sql += " AND cena_kc >= ?";
            countSql += " AND cena_kc >= ?";
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql += " AND cena_kc <= ?";
            countSql += " AND cena_kc <= ?";
            params.add(maxPrice);
        }
        if (publisher != null && !publisher.isEmpty()) {
            sql += " AND vydavatel LIKE ?";
            countSql += " AND vydavatel LIKE ?";
            params.add("%" + publisher + "%");
        }
        if (year != null) {
            sql += " AND rok_vydani = ?";
            countSql += " AND rok_vydani = ?";
            params.add(year);
        }

        PreparedStatement countStatement = connection.prepareStatement(countSql);
        for (int i = 0; i < params.size(); i++) {
            countStatement.setObject(i + 1, params.get(i));
        }
        ResultSet countResult = countStatement.executeQuery();
        int totalMatches = 0;
        if (countResult.next()) {
            totalMatches = countResult.getInt(1);
        }
        countResult.close();
        countStatement.close();

        int count = 10;
        int pageCorrection = Math.max(1, page);
        int pageCount = (int) Math.ceil((double) totalMatches / count);
        int offset = (pageCorrection - 1) * count;

        sql += " LIMIT ? OFFSET ?";
        params.add(count);
        params.add(offset);

        PreparedStatement statement = connection.prepareStatement(sql);
        for (int i = 0; i < params.size(); i++) {
            statement.setObject(i + 1, params.get(i));
        }

        ResultSet result = statement.executeQuery();
        ArrayList<Game> games = new ArrayList<>();

        while (result.next()) {
            games.add(new Game(
                    result.getInt("id"),
                    result.getString("nazev"),
                    result.getString("kategorie"),
                    result.getInt("delka_min"),
                    result.getInt("vek_od"),
                    result.getInt("cena_kc"),
                    result.getString("vydavatel"),
                    result.getInt("rok_vydani")
            ));
        }
        
        return new PageInfo(games, pageCorrection, count, totalMatches, pageCount );
    }

}