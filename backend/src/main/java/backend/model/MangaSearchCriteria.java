//package model;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class MangaSearchCriteria {
//
//    //object classes, not primitive int; we want null to mean "this filter wasn't specified"
//    private String title;
//    private List<Integer> authorIds = new ArrayList<>();
//    private String startDate;
//    private String endDate;
//    private String type;
//    private Double score;
//    private List<Integer> genreIds = new ArrayList<>(); // initialise lists by default, to ensure never NULL
//    private List<Integer> themeIds = new ArrayList<>();
//    private List<Integer> demographicIds = new ArrayList<>();
//    private List<Integer> serialisationId = new ArrayList<>();
//    private String status;
//    private MatchMode matchMode = MatchMode.ANY; //defaulting to ANY means existing URLs still work
//
//    private int page = 1;
//    private int pageSize = 21;
//
//    public MangaSearchCriteria() {
//    }
//
//    //Getters and setters
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public List<Integer> getAuthorIds() {
//        return authorIds;
//    }
//
//    public void setAuthorIds(List<Integer> authorIds) {
//        this.authorIds = authorIds;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getStartDate() {
//        return startDate;
//    }
//
//    public void setStartDate(String startDate) {
//        this.startDate = startDate;
//    }
//
//    public String getEndDate() {
//        return endDate;
//    }
//
//    public void setEndDate(String endDate) {
//        this.endDate = endDate;
//    }
//
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public Double getScore() {
//        return score;
//    }
//
//    public void setScore(Double score) {
//        this.score = score;
//    }
//
//    public List<Integer> getGenreIds() {
//        return genreIds;
//    }
//
//    public void setGenreIds(List<Integer> genreIds) {
//        this.genreIds = genreIds;
//    }
//
//    public List<Integer> getThemeIds() {
//        return themeIds;
//    }
//
//    public void setThemeIds(List<Integer> themeIds) {
//        this.themeIds = themeIds;
//    }
//
//    public List<Integer> getDemographicIds() {
//        return demographicIds;
//    }
//
//    public void setDemographicIds(List<Integer> demographicIds) {
//        this.demographicIds = demographicIds;
//    }
//
//    public List<Integer> getSerialisationId() {
//        return serialisationId;
//    }
//
//    public void setSerialisationId(List<Integer> serialisationId) {
//        this.serialisationId = serialisationId;
//    }
//
//    public MatchMode getMatchMode() {
//        return matchMode;
//    }
//
//    public void setMatchMode(MatchMode matchMode) {
//        this.matchMode = matchMode;
//    }
//
//    public int getPage() {
//        return page;
//    }
//
//    public void setPage(int page) {
//        this.page = Math.max(page, 1); // set minimum page as 1?
//    }
//
//    public int getPageSize() {
//        return pageSize;
//    }
//
//    public void setPageSize(int pageSize) {
//        this.pageSize = Math.clamp(pageSize, 1, 100); // cap maximum page size at 100
//    }
//
//    public int getOffset() {
//        return (page - 1) * pageSize; // the offset to add when displaying the first element of the page
//    }
//}