package com.springBoot.model;


public class ChatMessage {
	
	private long id;
	private String sender;
	private String content;
	
	public ChatMessage() {
		
	}
	public ChatMessage(String sender,String content) {
		this.sender=sender;
		this.content=content;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	
	

}
