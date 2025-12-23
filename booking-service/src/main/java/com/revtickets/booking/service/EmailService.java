package com.revtickets.booking.service;

import com.revtickets.booking.model.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendTicketEmail(String toEmail, Ticket ticket) {
        if (toEmail == null || toEmail.isEmpty()) {
            System.err.println("Cannot send email: Recipient email is null/empty");
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("Your RevTickets E-Ticket - " + ticket.getTicketId());
            
            StringBuilder body = new StringBuilder();
            body.append("Dear Customer,\n\n");
            body.append("Your booking is CONFIRMED! Here are your ticket details:\n\n");
            body.append("Booking ID: ").append(ticket.getId()).append("\n");
            body.append("Ticket ID: ").append(ticket.getTicketId()).append("\n");
            body.append("Title/Operator: ").append(ticket.getTitle()).append("\n");
            body.append("Type: ").append(ticket.getTicketType()).append("\n");
            body.append("From: ").append(ticket.getFromLocation()).append("\n");
            body.append("To: ").append(ticket.getToLocation()).append("\n");
            body.append("Journey Date/Time: ").append(ticket.getJourneyDateTime()).append("\n");
            body.append("Seats: ").append(ticket.getSeatNumbers()).append("\n");
            body.append("Total Amount: ₹").append(ticket.getTotalAmount()).append("\n");
            body.append("\nHave a safe journey!\n");
            body.append("RevTickets Team");

            message.setText(body.toString());
            
            mailSender.send(message);
            System.out.println("E-Ticket sent successfully to " + toEmail);
        } catch (Exception e) {
            System.err.println("Failed to send E-Ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
