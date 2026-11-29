package com.karthik.controller;

import com.karthik.dto.response.ApiResponse;
import com.karthik.dto.response.CollaboratorResponse;
import com.karthik.security.CurrentUser;
import com.karthik.security.UserPrincipal;
import com.karthik.service.CollaborationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diagrams/{diagramId}/collaborators")
@RequiredArgsConstructor
public class CollaboratorController {
    
    private final CollaborationService collaborationService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<CollaboratorResponse>>> getActiveCollaborators(
            @CurrentUser UserPrincipal currentUser,
            @PathVariable String diagramId) {
        List<CollaboratorResponse> response = collaborationService.getActiveCollaborators(diagramId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
