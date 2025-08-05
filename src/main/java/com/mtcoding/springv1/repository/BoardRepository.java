package com.mtcoding.springv1.repository;

import com.mtcoding.springv1.dto.BoardResponseDto;
import com.mtcoding.springv1.dto.BoardSaveRequestDto;
import com.mtcoding.springv1.entity.Board;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TransactionRequiredException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Repository
public class BoardRepository {
    @Autowired
    private final EntityManager em;

    public int save(String title, String content) throws TransactionRequiredException{
        Query query = em.createNativeQuery("insert into board_tb(title,content) values (?,?)");
        query.setParameter(1, title);
        query.setParameter(2, content);
        return query.executeUpdate();   //insert, delete, update에 사용
    }
    public int updateById(int id, String title, String content) throws TransactionRequiredException {
        Query updateQuery = em.createNativeQuery("update board_tb set title=?,content=? where id=?");
        updateQuery.setParameter(1, title);
        updateQuery.setParameter(2, content);
        updateQuery.setParameter(3, id);
        return updateQuery.executeUpdate();
    }
    public int deleteById(int id) throws TransactionRequiredException{
        Query query = em.createNativeQuery("delete from board_tb where id=?");
        query.setParameter(1, id);
        return query.executeUpdate();
    }
    public Board findById(int id) {
        Query query = em.createNativeQuery("select id,title,content from board_tb where id = ?");
        query.setParameter(1, id);
        try{
            Object[] obs = (Object[]) query.getSingleResult();
            int v1 = (int)obs[0];
            String v2 = (String) obs[1];
            String v3 = (String) obs[2];
//        System.out.println("id : " + v1 + "\ntitle : " + v2 + "\ncontent : " + v3);
            //Entity Object Mapping
            return new Board(v1,v2,v3);
        }catch (RuntimeException e){
            return null;
        }
    }
    public Board findByIdV2(int id) {

        Query query = em.createNativeQuery("select id,title,content from board_tb where id = ?", Board.class);
        query.setParameter(1, id);
        try {
            return (Board) query.getSingleResult();
        }catch (RuntimeException e){
            return null;
        }
    }

    public List<Board> findAll() {
        Query query = em.createNativeQuery("select id,title,content from board_tb order by id");
        try{
            List<Object[]> obsList = query.getResultList();
            List<Board> boardList = new ArrayList<>();
            for(Object[] obs: obsList){
                int v1 = (int)obs[0];
                String v2 = (String) obs[1];
                String v3 = (String) obs[2];
                boardList.add(new Board(v1,v2,v3));
            }
            return boardList;
        }catch (RuntimeException e){
            return null;
        }
    }

    public List<Board> findAllV2() {
        Query query = em.createNativeQuery("select id,title,content from board_tb order by id", Board.class);
        try{
            return (List<Board>) query.getResultList();
        }catch (RuntimeException e){
            return null;
        }
    }
}
