package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cji.dto.MailDTO;
import com.cji.util.Connect;

public class DraftService {

    public static List<MailDTO> getDraftMails(int userId) {
        List<MailDTO> mails = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        

        try  {
        	conn = Connect.getConnection(); 
        	String sql = "SELECT m.mail_id, m.recipient_id, u.username AS recipient_name, m.subject, m.body, m.is_draft " +
                    "FROM mails m " +
                    "JOIN users u ON m.recipient_id = u.user_id " +
                    "WHERE m.sender_id = ? AND m.is_deleted_by_sender = 0 AND m.is_draft = 1 " +
                    "ORDER BY m.mail_id DESC";
        	 ps = conn.prepareStatement(sql);
             ps.setInt(1, userId);
             rs = ps.executeQuery();
             
            while (rs.next()) {
                MailDTO mail = new MailDTO();
                mail.setMailId(rs.getInt("mail_id"));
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
}
