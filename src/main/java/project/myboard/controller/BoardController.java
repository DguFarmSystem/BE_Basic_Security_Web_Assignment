package project.myboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.myboard.dto.BoardDto;
import project.myboard.service.BoardService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class BoardController {

    @Autowired
    private BoardService boardService;

    @GetMapping
    public List<BoardDto> getAllPosts() {
        return boardService.findAll();
    }

    @GetMapping("/{id}")
    public BoardDto getPost(@PathVariable Long id) {
        return boardService.findById(id);
    }

    @PostMapping
    public BoardDto createPost(@RequestBody BoardDto dto) {
        return boardService.save(dto);
    }

    @PatchMapping("/{id}")
    public BoardDto updatePost(@PathVariable Long id, @RequestBody BoardDto dto) {
        return boardService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        boardService.delete(id);
    }
}
