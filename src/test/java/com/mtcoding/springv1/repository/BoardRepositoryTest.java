package com.mtcoding.springv1.repository;

import com.mtcoding.springv1.entity.Board;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;

@Import(BoardRepository.class)
@DataJpaTest
public class BoardRepositoryTest {
    @Autowired
    private BoardRepository boardRepository;

    @Test
    public void deleteById_test(){
        System.out.println("deleteById_test");
        //given
        int id = 1;
        //when
        int result = 0;
        try{
            result = boardRepository.deleteById(id);
        }catch (RuntimeException e){
            System.out.println(e.getMessage() + " : 삭제 중 오류 발생\n");
            e.printStackTrace();
        }
        //then
        System.out.println(result+" row is deleted");
        try{
            Board board = boardRepository.findById(id);
            System.out.println("id:"+board.getId()+"\ntitle:"+board.getTitle()+"\ncontent:"+board.getContent());
        }catch (RuntimeException e){
            System.out.println("[" + id + "]ID board is not found");
        }
    }

    @Test
    public void updateById_test(){
        System.out.println("updateById_test");
        //given
        int id = 1;
        String title = "title";
        String content = "content";

        //when
        int result = 0;
        try{
            result = boardRepository.updateById(id,title,content);
        }catch (RuntimeException e){
            System.out.println(e.getMessage() + " : 수정 중 오류 발생\n");
            e.printStackTrace();
        }
        //then
        System.out.println(result+" row is updated");
        if(result==1){
            Board board = boardRepository.findById(id);
            System.out.println("id:"+board.getId()+"\ntitle:"+board.getTitle()+"\ncontent:"+board.getContent());
        }
    }

    @Test
    public void save_test(){
        System.out.println("save_test");
        //given
        String title = "title";
        String content = "content";
        
        //when
        int result = 0;
        try{
            result = boardRepository.save(title,content);
        }catch (RuntimeException e){
            System.out.println(e.getMessage() + " : 저장 중 오류 발생\n");
            e.printStackTrace();
        }
        //then
        System.out.println(result+" row is saved");
        if (result==1){
            Board board = boardRepository.findById(6);
            System.out.println("id:"+board.getId()+"\ntitle:"+board.getTitle()+"\ncontent:"+board.getContent());
        }
    }
    
    @Test
    public void findById_test() {
        System.out.println("good");
        //given
        int id = 6;

        //when
        Board board = boardRepository.findById(id);

        //eye (눈으로 검증하기)
        if(board!=null){
            System.out.println("id : " + board.getId() + ", title : " + board.getTitle() + ", content : " + board.getContent());
        }else{
            System.out.println("not found board number " + id);
        }
    }
    @Test
    public void findByIdV2_test() {
        System.out.println("good");
        //given
        int id = 6;

        //when
        Board board = boardRepository.findById(id);

        //eye (눈으로 검증하기)
        if(board!=null){
            System.out.println("id : " + board.getId() + ", title : " + board.getTitle() + ", content : " + board.getContent());
        }else{
            System.out.println("not found board number " + id);
        }
    }

    @Test
    public void findByAll_test() {
        List<Board> boardList = boardRepository.findAll();
        if(boardList!=null){
            for (Board board : boardList) {
                System.out.println("id : " + board.getId() + ", title : " + board.getTitle() + ", content : " + board.getContent());
            }
        }else{
            System.out.println("not found boards");
        }
    }
    @Test
    public void findByAllV2_test() {
        List<Board> boardList = boardRepository.findAll();
        if(boardList!=null){
            for (Board board : boardList) {
                System.out.println("id : " + board.getId() + ", title : " + board.getTitle() + ", content : " + board.getContent());
            }
        }else{
            System.out.println("not found boards");
        }
    }
}
