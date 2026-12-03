package mila.test_deskovky;

import java.util.ArrayList;

public class PageInfo {
    private ArrayList<Game> games;
    private int page;
    private int pageSize;
    private int totalMatches;
    private int pageCount;


    public PageInfo(ArrayList<Game> games, int page, int pageSize, int totalMatches, int pageCount) {
        this.games = games;
        this.page = page;
        this.pageSize = pageSize;
        this.totalMatches = totalMatches;
        this.pageCount = pageCount;

    }
    public ArrayList<Game> getGames() { return games; }
    public int getPage() { return page; }
    public int getPageSize() { return pageSize; }
    public int getTotalMatches() { return totalMatches; }
    public int getPageCount() { return pageCount; }

}
