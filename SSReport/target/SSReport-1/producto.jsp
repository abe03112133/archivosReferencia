<%@page import="logica.Produccion.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<div class="container-fluid">
    <%
        Producto prod = (Producto) request.getAttribute("producto");
    %>

    <div class="card shadow mb-4">
        <div class="card-header py-3">
            <h4 class="m-0 font-weight-bold text-primary">Producto</h4>
        </div>
        <div class="card-body">
            <form action="productoSV" method="post">

                <!-- Datos básicos -->
                <div class="form-group row">
                    <label class="col-sm-1 col-form-label">Código:</label>
                    <div class="col-sm-2 mr-4">
                        <input type="number" class="form-control" name="codigo" value="<%= (prod != null) ? prod.getCodigo() : ""%>" required>
                    </div>

                    <label class="col-sm-1 col-form-label">Nombre:</label>
                    <div class="col-sm-2 mr-4">
                        <input type="text" class="form-control" name="nombre" value="<%= (prod != null) ? prod.getNombre() : ""%>" required>
                    </div>

                    <label class="col-sm-1 col-form-label">Abrev:</label>
                    <div class="col-sm-1">
                        <input type="text" class="form-control" name="codNombre" value="<%= (prod != null) ? prod.getCodNombre() : ""%>" required>
                    </div>
                </div>
                <hr>

                <!-- tMasa -->
                <div class="form-group row">
                    <label class="col-sm-2 col-form-label">Temperatura de Masa:</label>
                    <div class="col-sm-2">
                        <input type="number" step="0.1" class="form-control" name="tMasaMin" 
                               value="<%= (prod != null) ? prod.gettMasaMin() : ""%>" placeholder="Min">
                    </div>
                    <div class="col-sm-2">
                        <input type="number" step="0.1" class="form-control" name="tMasaMax" 
                               value="<%= (prod != null) ? prod.gettMasaMax() : ""%>" placeholder="Max">
                    </div>
                </div>

                <hr>
                <div class="row">
                    <!-- Formadora -->
                    <div class="col-md-4">
                        <h5>Formadora</h5>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Altura:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fAlturaMin" value="<%= (prod != null) ? prod.getfAlturaMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fAlturaMax" value="<%= (prod != null) ? prod.getfAlturaMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Largo:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fLargoMin" value="<%= (prod != null) ? prod.getfLargoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fLargoMax" value="<%= (prod != null) ? prod.getfLargoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Ancho:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fAnchoMin" value="<%= (prod != null) ? prod.getfAnchoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fAnchoMax" value="<%= (prod != null) ? prod.getfAnchoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Peso:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fPesoMin" value="<%= (prod != null) ? prod.getfPesoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="fPesoMax" value="<%= (prod != null) ? prod.getfPesoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                    </div>

                    <!-- Horno -->
                    <div class="col-md-4">
                        <h5>Horno</h5>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Altura:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hAlturaMin" value="<%= (prod != null) ? prod.gethAlturaMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hAlturaMax" value="<%= (prod != null) ? prod.gethAlturaMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Largo:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hLargoMin" value="<%= (prod != null) ? prod.gethLargoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hLargoMax" value="<%= (prod != null) ? prod.gethLargoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Ancho:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hAnchoMin" value="<%= (prod != null) ? prod.gethAnchoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hAnchoMax" value="<%= (prod != null) ? prod.gethAnchoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Peso:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hPesoMin" value="<%= (prod != null) ? prod.gethPesoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="hPesoMax" value="<%= (prod != null) ? prod.gethPesoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                    </div>

                    <!-- Producto Terminado -->
                    <div class="col-md-4">
                        <h5>Producto Terminado</h5>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Altura:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tAlturaMin" value="<%= (prod != null) ? prod.gettAlturaMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tAlturaMax" value="<%= (prod != null) ? prod.gettAlturaMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Largo:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tLargoMin" value="<%= (prod != null) ? prod.gettLargoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tLargoMax" value="<%= (prod != null) ? prod.gettLargoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Ancho:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tAnchoMin" value="<%= (prod != null) ? prod.gettAnchoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tAnchoMax" value="<%= (prod != null) ? prod.gettAnchoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-3 col-form-label">Peso:</label>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tPesoMin" value="<%= (prod != null) ? prod.gettPesoMin() : ""%>" placeholder="Min">
                            </div>
                            <div class="col-sm-3">
                                <input type="number" step="0.1" class="form-control" name="tPesoMax" value="<%= (prod != null) ? prod.gettPesoMax() : ""%>" placeholder="Max">
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-group text-right mt-4">
                    <button type="submit" class="btn btn-success">Guardar</button>
                    <a href="productoSV" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </div>
    </div>
</div>

<%@include file="componentes/piePagina.jsp" %>
