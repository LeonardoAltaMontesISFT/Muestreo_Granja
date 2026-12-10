package com.blacmircrosystems.Peso_granja.mapper;

import com.blacmircrosystems.Peso_granja.dto.request.DailyActivityRequest;
import com.blacmircrosystems.Peso_granja.dto.response.DailyActivityResponse;
import com.blacmircrosystems.Peso_granja.entity.DailyActivity;
import com.blacmircrosystems.Peso_granja.enums.DailyActivityStatus;
import org.springframework.stereotype.Component;

@Component
public class DailyActivityMapper {
    public DailyActivity toEntity(DailyActivityRequest request){
        DailyActivity dailyActivity = new DailyActivity();
        dailyActivity.setTitle(request.getTitle());
        dailyActivity.setDescription(request.getDescription());
        dailyActivity.setStatus(DailyActivityStatus.PENDING);
        return dailyActivity;
    }
    public DailyActivityResponse toResponse(DailyActivity dailyActivity){
        DailyActivityResponse response = new DailyActivityResponse();
        response.setTitle(dailyActivity.getTitle());
        response.setDescriiption(dailyActivity.getDescription());
        response.setId(dailyActivity.getId());
        response.setCreatedAt(dailyActivity.getCreatedAt());
        response.setNameVeterinarian(dailyActivity.getVeterinarian().getName());
        response.setStatus(dailyActivity.getStatus().name());
        return response;
    }
}
