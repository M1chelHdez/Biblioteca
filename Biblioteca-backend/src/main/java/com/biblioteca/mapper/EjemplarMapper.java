package com.biblioteca.mapper;

import com.biblioteca.dto.response.EjemplarResponse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EjemplarMapper {
    @Select("SELECT COUNT(1) FROM libro WHERE id = #{libroId}")
    int existsLibro(@Param("libroId") Long libroId);

    @Select("SELECT COUNT(1) FROM ejemplar WHERE id = #{id}")
    int existsById(@Param("id") Long id);

    @Select("SELECT estado FROM ejemplar WHERE id = #{id}")
    String getEstadoById(@Param("id") Long id);

    @Select("SELECT id, libro_id as libroId, codigo, estado FROM ejemplar WHERE libro_id = #{libroId} ORDER BY id DESC")
    List<EjemplarResponse> findByLibroId(@Param("libroId") Long libroId);

    @Select("SELECT id, libro_id as libroId, codigo, estado FROM ejemplar WHERE estado = 'DISPONIBLE' ORDER BY id DESC")
    List<EjemplarResponse> findDisponibles();

    @Insert("INSERT INTO ejemplar (libro_id, codigo, estado) VALUES (#{libroId}, #{codigo}, 'DISPONIBLE')")
    int insert(@Param("libroId") Long libroId, @Param("codigo") String codigo);

    @Update("UPDATE ejemplar SET estado = #{estado}, updated_at = SYSTIMESTAMP WHERE id = #{id}")
    int updateEstado(@Param("id") Long id, @Param("estado") String estado);

}
