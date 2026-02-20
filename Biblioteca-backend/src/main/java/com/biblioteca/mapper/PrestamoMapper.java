package com.biblioteca.mapper;

import com.biblioteca.dto.response.PrestamoResponse;
import org.apache.ibatis.annotations.*;

import java.util.Date;
import java.util.List;

@Mapper
public interface PrestamoMapper {
    @Select("SELECT COUNT(1) FROM prestamo WHERE id = #{id}")
    int existsById(@Param("id") Long id);

    @Select("SELECT estado FROM prestamo WHERE id = #{id}")
    String getEstadoById(@Param("id") Long id);

    @Select("SELECT COUNT(1) FROM estudiante WHERE id = #{id}")
    int existsEstudiante(@Param("id") Long id);

    @Select("SELECT COUNT(1) FROM libro WHERE id = #{id}")
    int existsLibro(@Param("id") Long id);

    @Select("SELECT COUNT(1) " +
            "FROM prestamo " +
            "WHERE estudiante_id = #{estudianteId} " +
            "AND estado = 'ACTIVO'")
    int countActivosByEstudiante(@Param("estudianteId") Long estudianteId);

    @Insert("INSERT INTO prestamo (libro_id, estudiante_id, fecha_prestamo, fecha_vencimiento, estado) " +
            "VALUES (#{libroId}, #{estudianteId}, SYSDATE, SYSDATE + #{diasVencimiento}, 'ACTIVO')")
    void insert(@Param("libroId") Long libroId,
                @Param("estudianteId") Long estudianteId,
                @Param("diasVencimiento") int diasVencimiento);

    @Update("UPDATE prestamo " +
            "SET estado = 'DEVUELTO', " +
            "fecha_devolucion = SYSDATE " +
            "WHERE id = #{id}")
    void marcarDevuelto(@Param("id") Long id);

    @Select("SELECT " +
            "p.id AS id, " +
            "p.libro_id AS libroId, " +
            "l.isbn AS libroIsbn, " +
            "l.titulo AS libroTitulo, " +
            "p.estudiante_id AS estudianteId, " +
            "e.matricula AS estudianteMatricula, " +
            "e.nombre AS estudianteNombre, " +
            "TO_CHAR(p.fecha_prestamo, 'YYYY-MM-DD') AS fechaPrestamo, " +
            "TO_CHAR(p.fecha_vencimiento, 'YYYY-MM-DD') AS fechaVencimiento, " +
            "TO_CHAR(p.fecha_devolucion, 'YYYY-MM-DD') AS fechaDevolucion, " +
            "p.estado AS estado " +
            "FROM prestamo p " +
            "JOIN libro l ON l.id = p.libro_id " +
            "JOIN estudiante e ON e.id = p.estudiante_id " +
            "ORDER BY p.id DESC")
    List<PrestamoResponse> list();
}
