package com.example.ticketing.service;

import com.example.ticketing.dto.CommentRequest;
import com.example.ticketing.dto.TicketRequest;
import com.example.ticketing.entity.*;
import com.example.ticketing.repository.CommentRepository;
import com.example.ticketing.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final CommentRepository commentRepository;
    private final UserService userService;

    public TicketService(TicketRepository ticketRepository, CommentRepository commentRepository, UserService userService) {
        this.ticketRepository = ticketRepository;
        this.commentRepository = commentRepository;
        this.userService = userService;
    }

    public Ticket createTicket(TicketRequest request, User user) {
        Ticket ticket = new Ticket();
        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());
        ticket.setPriority(request.getPriority() != null ? request.getPriority() : TicketPriority.MEDIUM);
        ticket.setCreatedBy(user);
        if (request.getAssigneeId() != null) {
            ticket.setAssignee(userService.getUserById(request.getAssigneeId()));
        }
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getUserTickets(User user) {
        return ticketRepository.findByCreatedBy(user);
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    public Comment addComment(Long ticketId, CommentRequest request, User user) {
        Ticket ticket = getTicketById(ticketId);
        Comment comment = new Comment();
        comment.setText(request.getText());
        comment.setUser(user);
        comment.setTicket(ticket);
        return commentRepository.save(comment);
    }

    public Ticket updateTicket(Long id, TicketRequest request, User user) {
        Ticket ticket = getTicketById(id);

        if (!user.getRoles().contains(Role.ADMIN) &&
            !ticket.getCreatedBy().getId().equals(user.getId()) &&
            !(user.getRoles().contains(Role.SUPPORT_AGENT) && ticket.getAssignee() != null && ticket.getAssignee().getId().equals(user.getId()))) {
            throw new RuntimeException("No permission");
        }

        if (request.getStatus() != null) ticket.setStatus(request.getStatus());
        if (request.getAssigneeId() != null) ticket.setAssignee(userService.getUserById(request.getAssigneeId()));
        if (request.getRating() != null) ticket.setRating(request.getRating());
        if (request.getFeedback() != null) ticket.setFeedback(request.getFeedback());

        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> searchTickets(TicketStatus status) {
        return status != null ? ticketRepository.findByStatus(status) : getAllTickets();
    }
}