package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cji.dto.MailDTO;
import com.cji.util.Connect;

public class TrashService {

    public static List<MailDTO> getTrashMails(int userId) {
        List<MailDTO> mails = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
       

        try {
            conn = Connect.getConnection();
        	 String sql = "SELECT m.mail_id, m.sender_id, u1.username AS sender_name, m.recipient_id, u2.username AS recipient_name, " +
                     "m.subject, m.body, m.is_draft " +
                     "FROM mails m " +
                     "JOIN users u1 ON m.sender_id = u1.user_id " +
                     "JOIN users u2 ON m.recipient_id = u2.user_id " +
                     "WHERE (m.sender_id = ? AND m.is_deleted_by_sender = 1) OR (m.recipient_id = ? AND m.is_deleted_by_recipient = 1) " +
                     "ORDER BY m.mail_id DESC";
        	 ps = conn.prepareStatement(sql);
             ps.setInt(1, userId);
             rs = ps.executeQuery();

            while (rs.next()) {
                MailDTO mail = new MailDTO();
                mail.setMailId(rs.getInt("mail_id"));
                mail.setSenderId(rs.getInt("sender_id"));
                mail.setSenderName(rs.getString("sender_name"));
                mail.setRecipientId(rs.getInt("recipient_id"));
                mail.setRecipientName(rs.getString("recipient_name"));
                mail.setSubject(rs.getString("subject"));
                mail.setBody(rs.getString("body"));
                mail.setDraft(rs.getBoolean("is_draft"));
                mails.add(mail);
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }

        return mails;
    }

    public static boolean permanentDeleteMail(int mailId) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean deleted = false;

        try {
            conn = Connect.getConnection();
            String sql = "DELETE FROM mails WHERE mail_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, mailId);

            int rows = ps.executeUpdate();
            deleted = rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }

        return deleted;
    }


}

