package com.library.library_api.mapper;

import com.library.library_api.entity.Book;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BookMapper {

    // 查询所有图书
    @Select("SELECT * FROM book")
    List<Book> findAll();

    // 新增图书
    @Insert("INSERT INTO book (title, author, stock) VALUES (#{title}, #{author}, #{stock})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Book book);

    // 根据 ID 删除图书
    @Delete("DELETE FROM book WHERE id = #{id}")
    int deleteById(Integer id);

    // 更新库存
    @Update("UPDATE book SET stock = #{stock} WHERE id = #{id}")
    int updateStock(@Param("id") Integer id, @Param("stock") Integer stock);
}