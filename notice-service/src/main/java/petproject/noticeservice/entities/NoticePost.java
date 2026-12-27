package petproject.noticeservice.entities;
import jakarta.persistence.*;
import tools.jackson.databind.annotation.JsonNaming;
import tools.jackson.databind.PropertyNamingStrategies;
import petproject.noticeservice.enums.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;

@Entity
@Table(name = "notice_posts")
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class NoticePost {

    public NoticePost() {}

    public NoticePost(
            Long userId,
            String title,
            String content,
            String imageKey,
            Double latitude,
            Double longitude,
            String address,
            NoticeType noticeType,
            NoticeStatus noticeStatus

    )
    {
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.imageKey = imageKey;
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
        this.noticeType = noticeType;
        this.noticeStatus = noticeStatus;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Column(name = "user_id", nullable = false, updatable = false)
    private Long userId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @Column(name = "image_key")
    private String imageKey;

    @Column
    private Double latitude;

    @Column
    private Double longitude;

    @Column
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "notice_type", nullable = false, length = 30)
    private NoticeType noticeType;

    @Enumerated(EnumType.STRING)
    @Column(name = "notice_status", nullable = false, length = 30)
    private NoticeStatus noticeStatus;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public void setPostId(Long postId){
        this.postId = postId;
    }

    public Long getPostId(){
        return this.postId;
    }

    public void setUserId(Long userId){
        this.userId = userId;
    }

    public Long getUserid(){
        return this.userId;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }

    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return this.content;
    }

    public void setImageKey(String imageKey){
        this.imageKey = imageKey;
    }

    public String getImageKey(){
        return this.imageKey;
    }

    public void setLatitude(Double latitude){
        this.latitude = latitude;
    }

    public Double getLatitude(){
        return this.latitude;
    }

    public void setLongitude(Double longitude){
        this.longitude = longitude;
    }

    public Double getLongitude(){
        return this.longitude;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getAddress(){
        return this.address;
    }

    public void setNoticeType(NoticeType noticeType){
        this.noticeType = noticeType;
    }

    public NoticeType getNoticeType(){
        return this.noticeType;
    }

    public void setNoticeStatus(NoticeStatus noticeStatus){
        this.noticeStatus = noticeStatus;
    }

    public NoticeStatus getNoticeStatus(){
        return this.noticeStatus;
    }

    public Instant getCreatedAt(){
        return this.createdAt;
    }

    public Instant getUpdatedAt(){
        return this.updatedAt;
    }
}
