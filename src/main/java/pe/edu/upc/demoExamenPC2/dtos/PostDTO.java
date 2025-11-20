package pe.edu.upc.demoExamenPC2.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public class PostDTO {
    private int idPost;

    private String titlePost;

    private String contentPost;

    private LocalTime timePost;

    private LocalDate datePost;

    private String typeVisibilityPost;

    private Boolean statePost;

    public int getIdPost() {
        return idPost;
    }

    public void setIdPost(int idPost) {
        this.idPost = idPost;
    }

    public String getTitlePost() {
        return titlePost;
    }

    public void setTitlePost(String titlePost) {
        this.titlePost = titlePost;
    }

    public String getContentPost() {
        return contentPost;
    }

    public void setContentPost(String contentPost) {
        this.contentPost = contentPost;
    }

    public LocalTime getTimePost() {
        return timePost;
    }

    public void setTimePost(LocalTime timePost) {
        this.timePost = timePost;
    }

    public LocalDate getDatePost() {
        return datePost;
    }

    public void setDatePost(LocalDate datePost) {
        this.datePost = datePost;
    }

    public String getTypeVisibilityPost() {
        return typeVisibilityPost;
    }

    public void setTypeVisibilityPost(String typeVisibilityPost) {
        this.typeVisibilityPost = typeVisibilityPost;
    }

    public Boolean getStatePost() {
        return statePost;
    }

    public void setStatePost(Boolean statePost) {
        this.statePost = statePost;
    }
}
