/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp4.tp4.Model;

/**
 *
 * @author sabrine
 */
public class MessageDTO {
    private String author;
    private String to;
    private String content;

    public MessageDTO() {
    }

    public MessageDTO(String author, String to, String content) {
        this.author = author;
        this.to = to;
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}



