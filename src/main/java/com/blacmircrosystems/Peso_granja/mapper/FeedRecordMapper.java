package com.blacmircrosystems.Peso_granja.mapper;

import com.blacmircrosystems.Peso_granja.dto.FeedRecordRequest;
import com.blacmircrosystems.Peso_granja.dto.response.FeedRecordResponse;
import com.blacmircrosystems.Peso_granja.entity.FeedRecord;
import org.springframework.stereotype.Component;

@Component
public class FeedRecordMapper {
    public FeedRecord toEntity(FeedRecordRequest request){
        FeedRecord feedRecord = new FeedRecord();
        feedRecord.setAmount(request.getAmount());
        return feedRecord;
    }
    public FeedRecordResponse toResponse(FeedRecord feedRecord){
        FeedRecordResponse response = new FeedRecordResponse();
        response.setId(feedRecord.getId());
        response.setAmount(feedRecord.getAmount());
        response.setRecordAt(feedRecord.getRecordAt());
        response.setConsumpPerBird(feedRecord.getConsumpPerBird());
        return response;
    }
}
