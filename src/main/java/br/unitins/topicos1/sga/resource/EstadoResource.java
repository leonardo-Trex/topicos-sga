package br.unitins.topicos1.sga.resource;

import java.util.List;

import br.unitins.topicos1.sga.dto.EstadoRequestDTO;
import br.unitins.topicos1.sga.dto.EstadoResponseDTO;
import br.unitins.topicos1.sga.mapper.EstadoMapper;
import br.unitins.topicos1.sga.model.Estado;
import br.unitins.topicos1.sga.service.EstadoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/estados")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstadoResource {

    @Inject
    EstadoService service;

    @GET
    public List<EstadoResponseDTO> buscarTodos() {
            
        return service.findAll()
                    .stream()
                    .map(e -> EstadoMapper.toResponseDTO(e))
                    .toList();
    }

    @GET
    @Path("/find/{nome}")
    public List<EstadoResponseDTO> buscarPeloNome(String nome) {
       
        return service.findByNome(nome)
                    .stream()
                    .map(e -> EstadoMapper.toResponseDTO(e))
                    .toList();
    }

    @GET
    @Path("/{id}")
    public EstadoResponseDTO buscarPeloId(Long id) {
        
        return EstadoMapper.toResponseDTO(service.findById(id));
    }

    @DELETE
    @Path("/{id}")
    public void deletar(Long id) {
        
        service.delete(id);
    }

    @POST
    public EstadoResponseDTO incluir(EstadoRequestDTO dto) {
        
        Estado estado = service.create(EstadoMapper.toEntity(dto));
        
        return EstadoMapper.toResponseDTO(estado);
    }


    @PUT
    @Path("/{id}")
    public void alterar(Long id, EstadoRequestDTO dto) {
        
        service.update(id, EstadoMapper.toEntity(dto));     
    }
}
