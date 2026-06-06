package com.example.newsletter.controller;

import com.example.newsletter.entity.Campaign;
import com.example.newsletter.service.CampaignService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping
    public List<Campaign> getAllCampaigns() {
        return campaignService.getAllCampaigns();
    }

    @PostMapping
    public Campaign saveCampaign(@RequestBody Campaign campaign) {
        return campaignService.saveCampaign(campaign);
    }

    @PostMapping("/{id}/send")
    public Campaign sendCampaign(@PathVariable Long id) {
        return campaignService.sendCampaign(id);
    }
}