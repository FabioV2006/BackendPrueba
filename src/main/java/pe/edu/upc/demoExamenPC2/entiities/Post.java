package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "Post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPost;

    @Column(name = "titlePost",length = 60, nullable = false)
    private String titlePost;

    @Column(name = "contentPost",length = 200, nullable = false)
    private String contentPost;

    @Column(name = "timePost", nullable = false)
    private LocalTime timePost;

    @Column(name = "datePost",nullable = false)
    private LocalDate datePost;

    @Column(name = "typeVisibilityPost",length = 35, nullable = false)
    private String typeVisibilityPost;

    @Column(name = "statePost",nullable = false)
    private Boolean statePost;

    public Post() {
    }

    public Post(int idPost, String titlePost, String contentPost, LocalTime timePost, LocalDate datePost, String typeVisibilityPost, Boolean statePost) {
        this.idPost = idPost;
        this.titlePost = titlePost;
        this.contentPost = contentPost;
        this.timePost = timePost;
        this.datePost = datePost;
        this.typeVisibilityPost = typeVisibilityPost;
        this.statePost = statePost;
    }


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
