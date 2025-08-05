package com.mtcoding.springv1.controller;

import com.mtcoding.springv1.dto.BoardDetailResponseDto;
import com.mtcoding.springv1.dto.BoardResponseDto;
import com.mtcoding.springv1.dto.BoardSaveRequestDto;
import com.mtcoding.springv1.entity.Board;
import com.mtcoding.springv1.service.BoardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

@Controller     // ds(Dispatcher Servlet)가 endPoint로 찾을 수 있고, 파일을 찾아서 응답
public class BoardController {
    private BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping("/board")
    public String list(HttpServletRequest request) {
//        List<BoardResponseDto> result = new ArrayList<>();
//        BoardResponseDto dto1 = new BoardResponseDto();
//        dto1.setTitle("제목1");
//        dto1.setId(1);
//        BoardResponseDto dto2 = new BoardResponseDto();
//        dto2.setTitle("제목2");
//        dto2.setId(2);
//        BoardResponseDto dto3 = new BoardResponseDto();
//        dto3.setTitle("제목3");
//        dto3.setId(3);
//        result.add(dto1);
//        result.add(dto2);
//        result.add(dto3);
        List<BoardResponseDto> result = boardService.getAll();
        request.setAttribute("models", result);
        return "board/list";    // text/html
    }
    @GetMapping("/board/{id}")
    public String detail(@PathVariable int id, HttpServletRequest request) {
        BoardDetailResponseDto board = boardService.getById(id);
        if(board == null){
            request.setAttribute("msg", "not found entity");
            return "redirect:/board";
        }
//        BoardDetailResponseDto dto = new BoardDetailResponseDto();
//        dto.setId(id);
//        dto.setTitle("제목"+id);
//        dto.setContent("내용" + id);
//        request.setAttribute("model", dto);
        request.setAttribute("model", board);
        return "board/detail";
    }
    @GetMapping("/board/save-form")
    public String saveForm(){
        return "board/save-form";
    }

    @GetMapping("/board/{id}/update-form")
    public String updateForm(@PathVariable("id") int id,HttpServletRequest request){
//        BoardDetailResponseDto dto = new BoardDetailResponseDto();
//        dto.setId(id);
//        dto.setTitle("제목"+id);
//        dto.setContent("내용"+id);
        BoardDetailResponseDto board = boardService.getById(id);
        if(board == null){
            request.setAttribute("msg", "not found entity");
            return "redirect:/board";
        }else{
            request.setAttribute("model", board);
            return "board/update-form";
        }
    }
    @PostMapping("/board/save")
    public String save(BoardSaveRequestDto dto,HttpServletRequest request){
//        System.out.println(dto.toString() + " is saved");
        int result = boardService.save(dto.getTitle(),dto.getContent());
        if(result != 1){
            request.setAttribute("msg", "save fail");
        }else{
            request.setAttribute("msg", "save success");
        }
        return "redirect:/board";
    }
    // localhost:8080/board?title=[?] -> Query String
    // localhost:8080/board/1 -> PathValue
    @PostMapping("/board/{id}/update")
    public String update(@PathVariable("id") int id, BoardSaveRequestDto dto,HttpServletRequest request){
//        System.out.println(dto.toString() + " is updated");
        int result = boardService.updateById(id, dto.getTitle(),dto.getContent());
        if(result != 1){
            request.setAttribute("msg", "update fail");
        }else {
            request.setAttribute("msg", "update success");
        }
        return "redirect:/board/"+id;
    }
    @PostMapping("/board/{id}/delete")
    public String delete(@PathVariable("id") int id, HttpServletRequest request){
//        System.out.println("board "+id+" deleted");
        int result = boardService.deleteById(id);
        if(result != 1){
            request.setAttribute("msg", "delete fail");
        }else{
            request.setAttribute("msg", "delete success");
        }
        return "redirect:/board";
    }
}
