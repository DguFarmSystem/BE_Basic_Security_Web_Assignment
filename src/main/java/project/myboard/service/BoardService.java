package project.myboard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.myboard.dto.BoardDto;
import project.myboard.entity.BoardEntity;
import project.myboard.repository.BoardRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BoardService {

    private final BoardRepository boardRepository;

    @Autowired
    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    // 전체 글 목록 조회
    public List<BoardDto> findAll() {
        return boardRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // 단일 글 조회
    public BoardDto findById(Long id) {
        BoardEntity entity = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 게시글이 없습니다."));
        return convertToDto(entity);
    }

    // 저장 (작성)
    public BoardDto save(BoardDto dto) {
        BoardEntity entity = convertToEntity(dto);
        BoardEntity saved = boardRepository.save(entity);
        return convertToDto(saved);
    }

    // 수정
    public BoardDto update(Long id, BoardDto dto) {
        BoardEntity entity = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("수정할 게시글이 없습니다."));

        entity.setTitle(dto.getTitle());
        entity.setContent(dto.getContent());

        BoardEntity updated = boardRepository.save(entity);
        return convertToDto(updated);
    }

    // 삭제
    public void delete(Long id) {
        if (!boardRepository.existsById(id)) {
            throw new RuntimeException("삭제할 게시글이 없습니다.");
        }
        boardRepository.deleteById(id);
    }

    // Entity → DTO 변환
    private BoardDto convertToDto(BoardEntity entity) {
        return BoardDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .build();
    }

    // DTO → Entity 변환
    private BoardEntity convertToEntity(BoardDto dto) {
        return BoardEntity.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .build();
    }
}
