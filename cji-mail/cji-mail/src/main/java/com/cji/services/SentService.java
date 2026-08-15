package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cji.dto.MailDTO;
import com.cji.util.Connect;

public class SentService {

    public static List<MailDTO> getSentMails(int userId) {
        List<MailDTO> mails = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = Connect.getConnection();
             String sql = "SELECT m.mail_id, m.recipient_id, u.username AS recipient_name, " +
                    "m.subject, m.body, m.is_draft " +
                    "FROM mails m " +
                    "JOIN users u ON m.recipient_id = u.user_id " +
                    "WHERE m.sender_id = ? AND m.is_deleted_by_sender = 0 AND m.is_draft = 0 " +
                    "ORDER BY m.created_at DESC";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();


            while (rs.next()) {
                MailDTO mail = new MailDTO();
                mail.setRecipientId(rs.getInt("recipient_id"));
                mail.setRecipientName(rs.getString("recipient_name"));
                mail.setSubject(rs.getString("subject"));
                mail.setBody(rs.getString("body"));
                mail.setDraft(rs.getBoolean("is_draft")); // keep track if it was draft
                mails.add(mail);
            }

            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }


        return mails;
    }
    public static boolean softDeleteBySender(int mailId, int senderId) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean updated = false;

        try {
            conn = Connect.getConnection();
            String sql = "UPDATE mails SET is_deleted_by_sender = 1 " +
                         "WHERE mail_id = ? AND sender_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, mailId);
            ps.setInt(2, senderId);

            int rows = ps.executeUpdate();
            updated = rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }

        return updated;
    }
}
