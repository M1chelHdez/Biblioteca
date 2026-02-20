package com.biblioteca.mapper;

import com.biblioteca.dto.response.LibroResponse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LibroMapper {
    @Select({
            "<script>",
            "SELECT id, isbn, titulo, autor, editorial, anio, activo",
            "FROM libro",
            "WHERE activo = 1",
            "<if test='search != null and search.trim() != \"\"'>",
            " AND (",
            "   LOWER(titulo) LIKE '%' || LOWER(#{search}) || '%'",
            "   OR LOWER(autor) LIKE '%' || LOWER(#{search}) || '%'",
            "   OR isbn LIKE '%' || #{search} || '%'",
            " )",
            "</if>",
            "ORDER BY id DESC",
            "</script>"
    })
    List<LibroResponse> findAll(@Param("search") String search);

    @Select("SELECT id, isbn, titulo, autor, editorial, anio, activo FROM libro WHERE id = #{id}")
    LibroResponse findById(@Param("id") Long id);

    @Select("SELECT COUNT(1) FROM libro WHERE id = #{id}")
    int existsById(@Param("id") Long id);

    @Insert("INSERT INTO libro (isbn, titulo, autor, editorial, anio) VALUES (#{isbn}, #{titulo}, #{autor}, #{editorial}, #{anio})")
    int insert(@Param("isbn") String isbn,
               @Param("titulo") String titulo,
               @Param("autor") String autor,
               @Param("editorial") String editorial,
               @Param("anio") Integer anio);

    @Update("UPDATE libro SET titulo=#{titulo}, autor=#{autor}, editorial=#{editorial}, anio=#{anio}, updated_at=SYSTIMESTAMP WHERE id=#{id}")
    int update(@Param("id") Long id,
               @Param("titulo") String titulo,
               @Param("autor") String autor,
               @Param("editorial") String editorial,
               @Param("anio") Integer anio);
}
