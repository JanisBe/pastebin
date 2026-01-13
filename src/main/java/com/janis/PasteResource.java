package com.janis;

import com.janis.model.Paste;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/pastes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PasteResource {

    @GET
    public List<Paste> getAll() {
        return Paste.listAll();
    }

    @GET
    @Path("/{id}")
    public Paste getOne(Long id) {
        return Paste.findById(id);
    }

    @POST
    @Transactional
    public Response create(Paste paste) {
        paste.persist();
        return Response.status(Response.Status.CREATED).entity(paste).build();
    }
    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Paste.deleteById(id);
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Paste update(@PathParam("id") Long id, Paste updatedPaste) {
        Paste entity = Paste.findById(id);
        if (entity == null) {
            throw new NotFoundException();
        }
        entity.title = updatedPaste.title;
        entity.content = updatedPaste.content;
        return entity;
    }
}