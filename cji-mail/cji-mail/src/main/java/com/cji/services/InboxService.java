package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cji.dto.MailDTO;
import com.cji.util.Connect;

public class InboxService {

    public static List<MailDTO> getInboxMails(int userId) {
        List<MailDTO> mails = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = Connect.getConnection();
            String sql = "SELECT m.mail_id, m.sender_id, u.username as sender_name, m.subject, m.body, m.created_at " +
                    "FROM mails m " +
                    "JOIN users u ON m.sender_id = u.user_id " +
                    "WHERE m.recipient_id = ? AND m.is_deleted_by_recipient = 0 AND m.is_draft = 0 " +
                    "ORDER BY m.created_at DESC";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            while (rs.next()) {
                MailDTO mail = new MailDTO();
                mail.setSenderId(rs.getInt("sender_id"));
                mail.setSenderName(rs.getString("sender_name"));
                mail.setSubject(rs.getString("subject"));
                mail.setBody(rs.getString("body"));
                mail.setDraft(false);
                mail.setRecipientId(userId);
                // You can add a senderName field if you want to display it
                mails.add(mail);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }

        return mails;
    }
    
	public static boolean softDeleteByRecipient(int mailId, int recipientId) {
		// TODO Auto-generated method stub
		Connection conn = null;
        PreparedStatement ps = null;
        boolean updated = false;

        try {
            conn = Connect.getConnection();
            String sql = "UPDATE mails SET is_deleted_by_recipient = 1 " +
                         "WHERE mail_id = ? AND recipient_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, mailId);
            ps.setInt(2, recipientId);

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
