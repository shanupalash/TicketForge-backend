package com.example.ticketing.controller;

import com.example.ticketing.dto.CommentRequest;
import com.example.ticketing.dto.TicketRequest;
import com.example.ticketing.entity.Comment;
import com.example.ticketing.entity.Ticket;
import com.example.ticketing.entity.TicketStatus;
import com.example.ticketing.entity.User;
import com.example.ticketing.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "http://localhost:3000")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody TicketRequest request, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(ticketService.createTicket(request, user));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getMyTickets(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(ticketService.getUserTickets(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> get(@PathVariable Long id) {
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long id, @RequestBody CommentRequest request, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(ticketService.addComment(id, request, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> update(@PathVariable Long id, @RequestBody TicketRequest request, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(ticketService.updateTicket(id, request, user));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Ticket>> search(@RequestParam(required = false) TicketStatus status) {
        return ResponseEntity.ok(ticketService.searchTickets(status));
    }
}