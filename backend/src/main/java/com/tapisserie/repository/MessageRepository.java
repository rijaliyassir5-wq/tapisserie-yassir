package com.tapisserie.repository;

import com.tapisserie.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    /** Full conversation between two users, oldest first. */
    @Query("""
            SELECT m FROM Message m
            WHERE (m.senderId = :a AND m.receiverId = :b)
               OR (m.senderId = :b AND m.receiverId = :a)
            ORDER BY m.createdAt ASC
            """)
    List<Message> findConversation(@Param("a") Long a, @Param("b") Long b);

    /** Distinct user ids that the given user has exchanged messages with. */
    @Query("""
            SELECT DISTINCT CASE WHEN m.senderId = :userId THEN m.receiverId ELSE m.senderId END
            FROM Message m
            WHERE m.senderId = :userId OR m.receiverId = :userId
            """)
    List<Long> findConversationPartnerIds(@Param("userId") Long userId);
}
