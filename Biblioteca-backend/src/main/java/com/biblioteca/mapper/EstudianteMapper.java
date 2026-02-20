package com.biblioteca.mapper;

import com.biblioteca.dto.response.EstudianteResponse;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EstudianteMapper {
    @Select({
            "<script>",
            "SELECT id, matricula, nombre, email, activo",
            "FROM estudiante",
            "WHERE activo = 1",
            "<if test='search != null and search.trim() != \"\"'>",
            " AND (",
            "   LOWER(nombre) LIKE '%' || LOWER(#{search}) || '%'",
            "   OR matricula LIKE '%' || #{search} || '%'",
            " )",
            "</if>",
            "ORDER BY id DESC",
            "</script>"
    })
    List<EstudianteResponse> findAll(@Param("search") String search);

    @Select("SELECT id, matricula, nombre, email, activo FROM estudiante WHERE id = #{id}")
    EstudianteResponse findById(@Param("id") Long id);

    @Select("SELECT COUNT(1) FROM estudiante WHERE id = #{id}")
    int existsById(@Param("id") Long id);

    @Insert("INSERT INTO estudiante (matricula, nombre, email) VALUES (#{matricula}, #{nombre}, #{email})")
    int insert(@Param("matricula") String matricula,
               @Param("nombre") String nombre,
               @Param("email") String email);
}
