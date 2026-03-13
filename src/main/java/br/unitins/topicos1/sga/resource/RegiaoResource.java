package br.unitins.topicos1.sga.resource;

import br.unitins.topicos1.sga.model.Regiao;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("regioes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RegiaoResource {


    @GET
    public Regiao[] buscarTodos() {
            
        return Regiao.values();
    }

    //@GET
    //@Path("/find/{nome}")
    //public List<EstadoResponseDTO> buscarPeloNome(String nome) {
       
     //   return service.findByNome(nome)
    //                .stream()
    //                .map(e -> EstadoMapper.toResponseDTO(e))
    //                .toList();
    //}

    @GET
    @Path("/{id}")
    public Regiao buscarPeloId(Long id) {
        
        return Regiao.valueOf(id);
    }

}
