package project.myboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import project.myboard.dto.BoardDto;
import project.myboard.service.BoardService;

import java.util.List;

@Controller
@RequestMapping("/board")
public class BoardPageController {

    @Autowired
    private BoardService boardService;

    // 게시글 목록 페이지
    @GetMapping("/list")
    public String listPage(Model model) {
        List<BoardDto> posts = boardService.findAll();
        model.addAttribute("posts", posts);
        return "board/list"; // templates/board/list.html
    }

    // 게시글 작성 폼
    @GetMapping("/post")
    public String postForm(Model model) {
        model.addAttribute("post", new BoardDto());
        return "board/post"; // templates/board/post.html
    }

    // 게시글 상세 보기
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        BoardDto post = boardService.findById(id);
        model.addAttribute("post", post);
        return "board/detail"; // templates/board/detail.html
    }

    // 게시글 수정 폼
    @GetMapping("/update/{id}")
    public String updateForm(@PathVariable Long id, Model model) {
        BoardDto post = boardService.findById(id);
        model.addAttribute("post", post);
        return "board/update"; // templates/board/update.html
    }
}
