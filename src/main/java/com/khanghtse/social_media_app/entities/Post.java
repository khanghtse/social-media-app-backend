package com.khanghtse.social_media_app.entities;

import com.khanghtse.social_media_app.enums.PostPrivacy;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post extends BaseEntity{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id") // Nullable (nếu null là bài cá nhân)
    private Group group;

    @Column(columnDefinition = "TEXT")
    private String content;

    // Map cột JSONB "media_urls" sang List<String>
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "media_urls", columnDefinition = "jsonb")
    @Builder.Default
    private List<String> mediaUrls = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private PostPrivacy privacy = PostPrivacy.PUBLIC;

    // Self-reference cho chức năng Share
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shared_from_post_id")
    private Post sharedFromPost;
}
