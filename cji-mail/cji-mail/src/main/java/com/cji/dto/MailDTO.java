package com.cji.dto;

public class MailDTO {
    private int mailId;          // <-- new
    private int senderId;
    private String senderName;
    private int recipientId;
    private String recipientName;
    private String subject;
    private String body;
    private boolean isDraft;
    private boolean isDeletedBySender;
    private boolean isDeletedByRecipient;


    // getters and setters
    public int getMailId() { return mailId; }
    public void setMailId(int mailId) { this.mailId = mailId; }

    public int getSenderId() { return senderId; }
    public void setSenderId(int senderId) { this.senderId = senderId; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public int getRecipientId() { return recipientId; }
    public void setRecipientId(int recipientId) { this.recipientId = recipientId; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public boolean isDraft() { return isDraft; }
    public void setDraft(boolean isDraft) { this.isDraft = isDraft; }
    
	public boolean isDeletedBySender() {
		return isDeletedBySender;
	}
	public void setDeletedBySender(boolean isDeletedBySender) {
		this.isDeletedBySender = isDeletedBySender;
	}
	public boolean isDeletedByRecipient() {
		return isDeletedByRecipient;
	}
	public void setDeletedByRecipient(boolean isDeletedByRecipient) {
		this.isDeletedByRecipient = isDeletedByRecipient;
	}
}
