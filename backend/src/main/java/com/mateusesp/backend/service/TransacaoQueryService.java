package com.mateusesp.backend.service;

import com.mateusesp.backend.dto.TransacaoResumoDTO;
import com.mateusesp.backend.model.Moeda;
import com.mateusesp.backend.model.TransacaoStatus;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransacaoQueryService {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public TransacaoQueryService(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TransacaoResumoDTO> getExtract(String nomeCedente, Moeda moedaPagamento, LocalDate startDate, LocalDate endDate) {
        StringBuilder sql = new StringBuilder("""
            SELECT 
                t.id as transacao_id, 
                r.cedente_name, 
                r.face_value, 
                t.discount_value, 
                t.net_value, 
                t.pagamento_moeda, 
                t.status, 
                t.created_at
            FROM transacaos t
            JOIN recebivels r ON t.recebivel_id = r.id
            WHERE 1=1
        """);

        MapSqlParameterSource params = new MapSqlParameterSource();

        if (StringUtils.hasText(nomeCedente)) {
            sql.append(" AND r.cedente_name ILIKE :nomeCedente ");
            params.addValue("nomeCedente", "%" + nomeCedente + "%");
        }

        if (moedaPagamento != null) {
            sql.append(" AND t.pagamento_moeda = :moedaPagamento ");
            params.addValue("moedaPagamento", moedaPagamento.name());
        }

        if (startDate != null) {
            sql.append(" AND t.created_at >= :startDate ");
            params.addValue("startDate", startDate.atStartOfDay());
        }

        if (endDate != null) {
            sql.append(" AND t.created_at <= :endDate ");
            params.addValue("endDate", endDate.atTime(23, 59, 59));
        }
        
        sql.append(" ORDER BY t.created_at DESC");

        return jdbcTemplate.query(sql.toString(), params, (rs, rowNum) -> new TransacaoResumoDTO(
                rs.getLong("transacao_id"),
                rs.getString("cedente_name"),
                rs.getBigDecimal("face_value"),
                rs.getBigDecimal("discount_value"),
                rs.getBigDecimal("net_value"),
                Moeda.valueOf(rs.getString("pagamento_moeda")),
                TransacaoStatus.valueOf(rs.getString("status")),
                rs.getTimestamp("created_at").toLocalDateTime()
        ));
    }
}
