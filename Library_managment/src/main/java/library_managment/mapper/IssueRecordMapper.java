package library_managment.mapper;

import library_managment.dto.requestDTO.IssueRecordRequestDTO;
import library_managment.dto.responseDTO.IssueRecordResponseDTO;
import library_managment.entity.IssueRecord;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class IssueRecordMapper {
    private final ModelMapper modelMapper;

    public IssueRecordMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    public IssueRecord toEntity(IssueRecordRequestDTO dto){
        return modelMapper.map(dto,IssueRecord.class);
    }
    public IssueRecordResponseDTO toResponse(IssueRecord issueRecord){
        return modelMapper.map(issueRecord,IssueRecordResponseDTO.class);
    }
}
