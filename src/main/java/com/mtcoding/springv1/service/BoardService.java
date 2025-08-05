package com.mtcoding.springv1.service;

import com.mtcoding.springv1.dto.BoardDetailResponseDto;
import com.mtcoding.springv1.dto.BoardResponseDto;
import com.mtcoding.springv1.dto.BoardSaveRequestDto;
import com.mtcoding.springv1.entity.Board;
import com.mtcoding.springv1.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class BoardService {
    @Autowired
    private final BoardRepository boardRepository;

    public List<BoardResponseDto> getAll() {
        List<Board> boardList = boardRepository.findAll();
        List<BoardResponseDto> result = new ArrayList<>();
        for (Board board : boardList) {
            result.add(mappingToDto(board));
        }
        return result;
    }

    public BoardDetailResponseDto getById(int id) {
        Board board = boardRepository.findById(id);
        return mappingToDetailDto(board);
    }
    @Transactional
    public int save(BoardSaveRequestDto dto) {
        return boardRepository.save(dto.getTitle(),dto.getContent());
    }

    @Transactional
    public int updateById(int id, BoardSaveRequestDto dto) {
        if (isExistById(id)) {
            return boardRepository.updateById(id,dto.getTitle(),dto.getContent());
        }
        return -1;
    }
    @Transactional
    public int deleteById(int id) {
        if (isExistById(id)) {
            return boardRepository.deleteById(id);
        }
        return -1;
    }
    private boolean isExistById(int id) {
        return getById(id) != null;
    }

    private BoardResponseDto mappingToDto(Board board) {
        if (board == null) {
            return null;
        }
        try{
            BoardResponseDto dto = new BoardResponseDto();
            dto.setId(board.getId());
            dto.setTitle(board.getTitle());
            return dto;
        }catch (Exception e){
            System.out.println(e.getMessage() + " [mapping problem]");
            return null;
        }
    }
    private BoardDetailResponseDto mappingToDetailDto(Board board) {
        if (board == null) {
            return null;
        }
        try{
            BoardDetailResponseDto dto = new BoardDetailResponseDto();
            dto.setId(board.getId());
            dto.setTitle(board.getTitle());
            dto.setContent(board.getContent());
            return dto;
        }catch (Exception e){
            System.out.println(e.getMessage() + " [mapping problem]");
            return null;
        }
    }
}
