package projetocodebar.projetofaculdadecodebar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetocodebar.projetofaculdadecodebar.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

