<%@page import="logica.Produccion.Produccion"%>
<%@page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabeceraBat.jsp" %>

<script>
    function getCurrentTime() {
        const now = new Date();
        const hours = String(now.getHours()).padStart(2, '0');
        const minutes = String(now.getMinutes()).padStart(2, '0');
        const seconds = String(now.getSeconds()).padStart(2, '0');
        const currentTime = hours + ":" + minutes + ":" + seconds;
        return currentTime;
    }

    let activeField = null;

// Mostrar el teclado numérico cuando un campo es clickeado
    function showKeypad(field) {
        activeField = field;  // Establecer el campo activo
        const numericKeypad = document.getElementById('numericKeypad');
    }

// Agregar el valor del teclado numérico al campo activo
    function inputNumeric(value) {
        if (activeField) {
            if (value === 'C') {
                activeField.value = ''; // Borrar el contenido del campo
            } else {
                // Si el valor es un punto, evitar agregar otro si ya existe uno
                if (value === '.' && activeField.value.includes('.')) {
                    return; // No agregar otro punto
                }
                activeField.value += value;  // Agregar el valor al campo activo
            }
        }
    }
</script>
<!-- Contenido de la página -->
<div class="container-fluid ml-5">
    <%        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM");
    
        List<Produccion> listaProdA = (List) request.getSession().getAttribute("listaProdActiva");%>
   
    <!-- Modal produccion -->    
    <div id="modalProduccion" class="modal fade" tabindex="-1" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Seleccionar Producción</h5>
                    <button type="button" class="btn-close" id="btnCerrarModal" disabled onclick="cerrarModal()"></button>
                </div>
                <div class="modal-body">
                    <ul id="listaProdActiva" class="list-group">
                        <% if (listaProdA != null && !listaProdA.isEmpty()) {
                                for (Produccion prod : listaProdA) {%>
                        <li class="list-group-item" onclick="seleccionarProduccion(this,<%=prod.getIdProduccion()%>)">
                            <%=sdf.format(prod.getFecha()) + " - " + prod.getIdProducto().getNombre()%>
                        </li>
                        <% }
                        } else { %>
                        <li class="list-group-item text-muted">No hay producciones disponibles</li>
                            <% }%>
                    </ul>
                </div>
            </div>
        </div>
    </div>
    <div class="d-flex justify-content-between align-items-center w-100">
        <form id="formNuevaProd" action="nuevoLoteSV" method="GET">
            <h1 class="h4 text-gray-900 mb-4" style="white-space: nowrap;">
                <button type="button" class="btn-circle btn-sm btn-warning" onclick="showKeypad(null), nuevaProduccion()">❌</button>
                Producción:  <span id="prodActiva" style="white-space: nowrap;"></span>
            </h1>
            <div class="d-flex justify-content-center w-100">
                <div class="ml-3">
                    <input type="hidden" id="prodActual" name="prodActual" value=""/>
                    <input type="hidden" id="usuActual" name="usuActual" value="<%=user%>"/>
                </div>
            </div>
        </form>
    </div>
    <!-- Formulario principal -->
    <div>
        <!-- Sección 1: Harina y Azucar -->
        <div class="row">
            <div class="col-md-6">
                <div class="row">
                    <div class="col-md-6">
                        <h6>Datos</h6>
                        <div class="form-group row">
                            <label for="siloT" class="col-sm-3 col-form-label text-left">Silo</label>
                            <div class="col-sm-9 mb-3 mb-sm-0">
                                <div class="input-group">
                                    <input type="number" id="siloT" name="siloT" class="form-control" disabled>
                                    <div class="input-group-append">
                                        <button type="button" id="btnCambioSilo" class="btn btn-secondary" onclick="cambioSilo(), showKeypad(null)">⟲</button>
                                    </div>
                                        <input type="number" id="cam" value="0">
                                </div>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label for="batchIdT" class="col-sm-3 col-form-label text-left">BatchId</label>
                            <div class="col-sm-9 mb-3 mb-sm-0">
                                <input type="text" id="batchIdT" name="batchIdT" class="form-control" onclick="showKeypad(this)" inputmode="numeric">
                            </div>
                        </div>
                    </div>

                    <!-- Sección 2: Harina y Azúcar -->
                    <div class="col-md-6">
                        <h6>Harina y Azúcar</h6>
                        <div class="form-group row">
                            <label for="harinaT" class="col-sm-3 col-form-label text-left">Harina</label>
                            <div class="col-sm-9 mb-3 mb-sm-0">
                                <input type="text" id="harinaT" name="harinaT" class="form-control"  onclick="showKeypad(this)" inputmode="numeric">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label for="azucarT" class="col-sm-3 col-form-label text-left">Azúcar</label>
                            <div class="col-sm-9 mb-3 mb-sm-0">
                                <input type="text" id="azucarT" name="azucarT" class="form-control"  onclick="showKeypad(this)" inputmode="numeric">
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <!-- Primera columna -->
                    <div class="col-md-6">
                        <div class="form-group row">
                            <label for="polveo" class="col-sm-3 col-form-label text-left">Polveo</label>
                            <div class="col-sm-9 mb-3 mb-sm-0">
                                <form id="formPolveo" action="nuevopolveoSV" method="POST">
                                    <div class="input-group">
                                        <input type="text" id="polveo" name="polveo" class="form-control" inputmode="numeric">
                                        <div class="input-group-append">
                                            <button type="button" id="btnPolveo" class="btn btn-success" onclick="showKeypad(null), guardarPolveo(this)">✚</button>
                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>

                    <!-- Segunda columna -->
                    <div class="col-md-6">
                        <div class="form-group row">
                            <div class="col-sm-12 mb-3 mb-sm-0">
                                <div class="input-group d-flex justify-content-end"">
                                    <button type="button" id="continuarBtn1" class="btn btn-secondary" onclick="continuarSeleccion(), showKeypad(null)">Continuar</button>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <hr>
                <div class="row">
                    <div class="col-md-12">
                        <h6>Seleccion de Batidora: Batch:&nbsp;<span id="batchIdS"></span></h6>
                        <div class="radio-buttons">
                            <div>
                                <input type="radio" id="batidora1" name="batidora" value="1">
                                <label for="batidora1">Batidora 1</label>
                            </div>
                            <div>
                                <input type="radio" id="batidora2" name="batidora" value="2">
                                <label for="batidora2">Batidora 2</label>
                            </div>
                        </div>
                        <div class="d-flex justify-content-center">
                            <button type="button" id="continuarBtn2" class="btn btn-secondary" onclick="continuarBatidora()">Confirmar</button>
                        </div>
                    </div>
                </div>

            </div>
            <!-- Teclado numerico -->
            <div class="col-md-5 ml-5">
                <div class="numeric-keypad" id="numericKeypad">
                    <button onclick="inputNumeric('1')">1</button>
                    <button onclick="inputNumeric('2')">2</button>
                    <button onclick="inputNumeric('3')">3</button>
                    <button onclick="inputNumeric('4')">4</button>
                    <button onclick="inputNumeric('5')">5</button>
                    <button onclick="inputNumeric('6')">6</button>
                    <button onclick="inputNumeric('7')">7</button>
                    <button onclick="inputNumeric('8')">8</button>
                    <button onclick="inputNumeric('9')">9</button>
                    <button onclick="inputNumeric('.')">.</button>
                    <button onclick="inputNumeric('0')">0</button>
                    <button class="close-btn" onclick="inputNumeric('C')">B</button>
                    <!--<button class="close-btn" data-value="C" onclick="inputNumeric('C')">BORRAR</button>-->
                </div>

            </div>
        </div>
        <!-- Fin seccion datos y seleccion -->
        <hr>
        <div class="row ml-5">
            <!-- Sección de Batidora 1 -->
            <div class="col-md-5 justify-content-center">
                <form id="formBatidora1" action="nuevoLoteSV" method="POST">
                    <h6 class="mb-4 mt-2">Batidora 1 Batch:&nbsp;<span id="batchB1"></span></h6>
                    <div class="form-group row" id="step1_1" data-stepnumber="1">
                        <label for="horaInicio1" class="col-sm-4 col-form-label text-left">Hora Inicio</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <div class="input-group">
                                <input type="text" id="horaInicio1" name="horaInicio1" class="form-control" disabled>
                                <div class="input-group-append">
                                    <button type="button" class="btn btn-secondary" onclick="setHoraInicio('horaInicio1', 'batchB1'), showKeypad(null)">⟲</button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="form-group row" id="step1_2" data-stepnumber="2" hidden>
                        <label for="tempHarina1" class="col-sm-4 col-form-label text-left">Temp. Harina</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempHarina1" name="tempHarina1" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step1_3" data-stepnumber="3" hidden>
                        <label for="tempAgua1" class="col-sm-4 col-form-label text-left">Temp. Agua</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempAgua1" name="tempAgua1" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step1_4" data-stepnumber="4" hidden>
                        <label for="cantidadAgua1" class="col-sm-4 col-form-label text-left">Cantidad Agua</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="cantidadAgua1" name="cantidadAgua1" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step1_5" data-stepnumber="5" hidden>
                        <label for="horaFinal1" class="col-sm-4 col-form-label text-left">Hora Final</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <div class="input-group">
                                <input type="text" class="form-control" id="horaFinal1" name="horaFinal1" disabled>
                                <div class="input-group-append">
                                    <button type="button" class="btn btn-secondary" onclick="setHoraFinal('horaFinal1'), showKeypad(null)">⟲</button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="form-group row" id="step1_6" data-stepNumber="6" hidden>
                        <label for="tempMasa1" class="col-sm-4 col-form-label text-left">Temp. Masa</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempMasa1" name="tempMasa1" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row justify-content-center" id="step1_7" data-stepnumber="7" hidden>
                        <button type="button" id="guardarBtn1" class="btn btn-primary" onclick="guardarB1(this), showKeypad(null)" >Guardar Datos</button>
                    </div>
                    <div class="col-md-12 d-flex justify-content-center mt-3">
                        <button type="button" id="prev1" class="btn btn-secondary mr-3" onclick="showKeypad(null), regresar1()">Regresar</button>
                        <button type="button" id="sig1" class="btn btn-secondary" onclick="showKeypad(null), siguiente1()">Siguiente</button>
                    </div>
                </form>
            </div>
            <!-- Sección de Batidora 2 -->
            <div class="col-md-5 justify-content-center">
                <form id="formBatidora2" action="nuevoLoteSV" method="POST">
                    <h6 class="mb-4 mt-2">Batidora 2 Batch:&nbsp;<span id="batchB2"></span></h6>
                    <div class="form-group row" id="step2_1" data-stepnumber="1">
                        <label for="horaInicio2" class="col-sm-4 col-form-label text-left">Hora Inicio</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <div class="input-group">
                                <input type="text" id="horaInicio2" name="horaInicio2" class="form-control" disabled>
                                <div class="input-group-append">
                                    <button type="button" class="btn btn-secondary" onclick="setHoraInicio('horaInicio2', 'batchB2'), showKeypad(null)">⟲</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="form-group row" id="step2_2" data-stepnumber="2" hidden>
                        <label for="tempHarina2" class="col-sm-4 col-form-label text-left">Temp. Harina</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempHarina2" name="tempHarina2" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step2_3" data-stepnumber="3" hidden>
                        <label for="tempAgua2" class="col-sm-4 col-form-label text-left">Temp. Agua</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempAgua2" name="tempAgua2" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step2_4" data-stepnumber="4" hidden>
                        <label for="cantidadAgua2" class="col-sm-4 col-form-label text-left">Cantidad Agua</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="cantidadAgua2" name="cantidadAgua2" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row" id="step2_5" data-stepnumber="5" hidden>
                        <label for="horaFinal2" class="col-sm-4 col-form-label text-left">Hora Final</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <div class="input-group">
                                <input type="text" class="form-control" id="horaFinal2" name="horaFinal2" disabled>
                                <div class="input-group-append">
                                    <button type="button" class="btn btn-secondary" onclick="setHoraFinal('horaFinal2'), showKeypad(null)">⟲</button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="form-group row" id="step2_6" data-stepnumber="6" hidden>
                        <label for="tempMasa2" class="col-sm-4 col-form-label text-left">Temp. Masa</label>
                        <div class="col-sm-5 mb-3 mb-sm-0">
                            <input type="text" class="form-control" id="tempMasa2" name="tempMasa2" onclick="showKeypad(this)" inputmode="numeric">
                        </div>
                    </div>
                    <div class="form-group row justify-content-center" id="step2_7" data-stepnumber="7" hidden>
                        <button type="button" id="guardarBtn2" class="btn btn-primary" onclick="guardarB2(this), showKeypad(null)" >Guardar Datos</button>
                    </div>
                    <div class="col-md-12 d-flex justify-content-center mt-3">
                        <button type="button" id="prev2" class="btn btn-secondary mr-3" onclick="showKeypad(null), regresar2()">Regresar</button>
                        <button type="button" id="sig2" class="btn btn-secondary" onclick="showKeypad(null), siguiente2()">Siguiente</button>
                    </div>
                </form>
            </div>
        </div>
        <hr>
        <div class="row ml-5">


        </div>
    </div>
    <!-- Modal -->
    <div class="modal fade" id="messageModal" tabindex="-1" role="dialog" aria-labelledby="messageModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-sm" role="document"> <!-- modal-sm hace que el modal sea más pequeño -->
            <div class="modal-content">
                <div class="modal-header text-center">
                    <h5 class="modal-title text-center" id="messageModalLabel">Atención!</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <div class="modal-body text-center" id="modalMessageBody">
                    <!-- El mensaje se insertará aquí -->
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Cerrar</button>
                </div>
            </div>
        </div>
    </div>

</div>


<script src="assets/js/descargas.js"></script>
<script src="assets/js/batidoras.js"></script>
<script src="assets/js/nuevoLote.js"></script>
<%@include file="componentes/piePagina.jsp" %>
