package com.example.newsletter.service;

import com.example.newsletter.entity.Campaign;
import com.example.newsletter.repository.CampaignRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    public Campaign saveCampaign(Campaign campaign) {
        return campaignRepository.save(campaign);
    }

    public Campaign sendCampaign(Long id) {
        Optional<Campaign> campaign = campaignRepository.findById(id);

        if (campaign.isPresent()) {
            Campaign c = campaign.get();
            c.setStatus("SENT");
            return campaignRepository.save(c);
        }

        return null;
    }
}