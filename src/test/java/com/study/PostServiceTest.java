package com.study;

import com.study.domain.comment.CommentRequest;
import com.study.domain.post.PostRequest;
import com.study.domain.post.PostService;
import com.study.domain.comment.CommentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PostServiceTest {

    @Autowired
    PostService postService;
    @Autowired
    CommentService commentService;

    @Test
    void save() {
        PostRequest params = new PostRequest();
        params.setTitle("1번 게시글 제목");
        params.setContent("1번 게시글 내용");
        params.setWriter("테스터");
        params.setNoticeYn(false);
        Long id = postService.savePost(params);
        System.out.println("생성된 게시글 ID : " + id);
    }

    @Test
    void saveByForeach() {
        for (int i = 1; i <= 1000; i++) {
            PostRequest params = new PostRequest();
            params.setTitle(i + "번 게시글 제목");
            params.setContent(i + "번 게시글 내용");
            params.setWriter("테스터" + i);
            params.setNoticeYn(false);
            postService.savePost(params);
        }
    }

//    @Test
//    void saveByForecachComment(){
//        for(int i = 1; i<=100; i++){
//            CommentRequest params = new CommentRequest();
//            params.setPostId(4001L);
//            params.setContent(i + "번 댓글 내용");
//            params.setWriter("최재유" + i);
//            commentService.saveComment(params);
//        }
//    }
}