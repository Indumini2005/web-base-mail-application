package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.cji.dto.MailDTO;
import com.cji.util.Connect;

public class ComposeService {

    public static boolean sendMail(MailDTO mailDTO) {
        boolean status = false;
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = Connect.getConnection();

            String sql = "INSERT INTO mails " +
                         "(sender_id, recipient_id, subject, body, is_draft, is_deleted_by_sender, is_deleted_by_recipient) " +
                         "VALUES (?, ?, ?, ?, ?, 0, 0)";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, mailDTO.getSenderId());
            ps.setInt(2, mailDTO.getRecipientId());
            ps.setString(3, mailDTO.getSubject());
            ps.setString(4, mailDTO.getBody());
            ps.setBoolean(5, mailDTO.isDraft());  // true if draft, false if sent

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }

        return status;
    }
}
