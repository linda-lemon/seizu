package backend.model;//package model;
//
///*
//FIXME Need to implement this!!!
//PaginatedResponse is a general DTO (Data Transfer Object), not a database model.
//
//Its only purpose is to send JSON to the frontend.
// */
//import java.util.List;
//
//public class PaginatedResponse<T> { // generic "type" of object; Manga, Author, Genre...
//
//    private final int page;
//    private final int pageSize;
//    private final int totalResults;
//    private final int totalPages;
//    private final List<T> results;
//
//    public PaginatedResponse(
//            int page,
//            int pageSize,
//            int totalResults,
//            List<T> results) {
//
//        this.page = page;
//        this.pageSize = pageSize;
//        this.totalResults = totalResults;
//        this.results = results;
//
//        this.totalPages = (int) Math.ceil((double) totalResults / pageSize);
//    }
//
//    public int getPage() {
//        return page;
//    }
//
//    public int getPageSize() {
//        return pageSize;
//    }
//
//    public int getTotalResults() {
//        return totalResults;
//    }
//
//    public int getTotalPages() {
//        return totalPages;
//    }
//
//    public List<T> getResults() {
//        return results;
//    }
//}