package com.khanghtse.social_media_app.entities;

import com.khanghtse.social_media_app.enums.ConversationType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "conversations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conversation extends BaseEntity{
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ConversationType type = ConversationType.DIRECT;

    @Column(length = 100)
    private String name; // Tên nhóm chat (nếu có)
}
