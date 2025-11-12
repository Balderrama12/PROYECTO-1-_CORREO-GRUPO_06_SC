/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo07sa.handler;

import com.grupo07sa.client.ClientSMTP;
import com.grupo07sa.dato.CommandDTO;
import com.grupo07sa.dato.CredentialDTO;
import com.grupo07sa.dato.MessageDTO;
import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.help.Lexer;
import com.grupo07sa.presentacion.FichaPresentation;
import com.grupo07sa.presentacion.UserPresentation;
import com.grupo07sa.service.CategoriaService;
import com.grupo07sa.service.CompraService;
import com.grupo07sa.service.DetallePagoService;
import com.grupo07sa.service.DetallePedidoService;
import com.grupo07sa.service.EnvioService;
import com.grupo07sa.service.MetodoPagoService;
import com.grupo07sa.service.PagoService;
import com.grupo07sa.service.PedidoService;
import com.grupo07sa.service.ProductoService;
import com.grupo07sa.service.RoleService;
import com.grupo07sa.service.TiendaService;

import com.grupo07sa.service.UserService;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author USER
 */
public class HanddlerMessage extends Thread {

    private MessageDTO mensajeEmisor;
    private CredentialDTO credencial;
    private ResponseDTO response;
    private ClientSMTP clientSMTP;
    private UserService userService;
    private RoleService roleService;
    private CategoriaService categoriaService;
    private TiendaService tiendaService;
    private ProductoService productoService;
    private MetodoPagoService metodoPagoService;
    private PedidoService pedidoService;
    private DetallePedidoService detallePedidoService;
    private EnvioService envioService;
    private PagoService pagoService;
    private DetallePagoService detallePagoService;
    private CompraService compraService;

    public HanddlerMessage(CredentialDTO credencial, MessageDTO mensajeEmisor) {
        this.mensajeEmisor = mensajeEmisor;
        this.credencial = credencial;
        this.clientSMTP = new ClientSMTP(credencial);
        this.userService = new UserService();
        this.roleService = new RoleService();
        this.categoriaService = new CategoriaService();
        this.tiendaService = new TiendaService();
        this.productoService = new ProductoService();
        this.metodoPagoService = new MetodoPagoService();
        this.pedidoService = new PedidoService();
        this.detallePedidoService = new DetallePedidoService();
        this.envioService = new EnvioService();
        this.pagoService = new PagoService();
        this.detallePagoService = new DetallePagoService();
        this.compraService = new CompraService();
    }

    public String startHTML() {
        return "<div style=\"background-color: #f7f3ef; color: #4b3b2f; font-family: Arial, sans-serif; padding: 20px;\">"
                + "  <div style=\"display: flex; justify-content: center; align-items: center; padding: 20px;\">"
                + "    <h1 style=\"color: #5a3e2b; font-size: 28px; letter-spacing: 1px; margin: 0;\">ARTE EN MADERA</h1>"
                + "  </div>"
                + "  <div style=\"display: flex; flex-wrap: wrap; justify-content: center; align-items: center; padding: 20px;\">"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[users];&body=LIST[users];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Usuario</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[roles];&body=LIST[roles];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Roles</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[categorias];&body=LIST[categorias];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Categorías</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[tiendas];&body=LIST[tiendas];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Tiendas</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[productos];&body=LIST[productos];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Productos</a>"
                + "  </div>"
                + "  <div style=\"display: flex; flex-wrap: wrap; justify-content: center; align-items: center; padding: 20px;\">"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[metodospago];&body=LIST[metodospago];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Métodos de Pago</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[pedidos];&body=LIST[pedidos];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Pedidos</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[detallepedidos];&body=LIST[detallepedidos];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Detalle de Pedido</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[envios];&body=LIST[envios];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Envíos</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[pagos];&body=LIST[pagos];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Pagos</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[detallepagos];&body=LIST[detallepagos];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Detalles de Pago</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?subject=LIST[compras];&body=LIST[compras];\" "
                + "       style=\"margin: 10px; padding: 20px 40px; font-size: 18px; text-align: center; color: #fff8f0; "
                + "              background-color: #7b4b2a; border-radius: 25px; text-decoration: none;\">Gestionar Compras</a>"
                + "  </div>"
                + "</div>";
    }

    public String errorHTML(String error) {
        return "<style>\n"
                + "    .container-title {\n"
                + "        display:flex;\n"
                + "        justify-content: center;\n"
                + "        align-content: center;\n"
                + "        color: red;\n"
                + "    }\n"
                + "    .error {\n"
                + "        width: 100%;\n"
                + "        margin:10px;\n"
                + "        padding: 20px;\n"
                + "        border: 1px solid red;\n"
                + "        color: red;\n"
                + "        font-weight: bold;\n"
                + "        text-align: center;\n"
                + "        margin-top: 20px;\n"
                + "    }\n"
                + "    .container-subtitle {\n"
                + "        margin: 10px;\n"
                + "        font-weight: 400px;\n"
                + "        color: red;\n"
                + "    }\n"
                + "</style>\n"
                + "<div class=\"container-title\">\n"
                + "    <h1>Error</h1>\n"
                + "</div>\n"
                + "<div class=\"error\">\n"
                + "    " + error + "\n"
                + "</div>\n"
                + "<p class=\"container-subtitle\">Puede ver la ayuda de los comandos colocando <strong>HELP[];</strong> o puede iniciar con las opciones usando el comando <strong>START[];</strong></p>\n"
                + "";
    }

    public String helpHTML() {
        return "<div style=\"background-color:#fdf7f0; font-family:Arial,sans-serif; color:#4b3b2f; padding:20px;\">"
                + "  <div style=\"text-align:center; padding-bottom:20px;\">"
                + "    <h1 style=\"margin:0; font-size:26px; color:#6e4b34;\">Comandos de ayuda</h1>"
                + "    <p style=\"margin:5px 0 0 0; font-size:16px; color:#8b5e3c;\">- ARTE EN MADERA -</p>"
                + "  </div>"
                + "  <div style=\"overflow-x:auto;\">"
                + "    <table style=\"width:100%; border-collapse:collapse;\">"
                + "      <tr style=\"background-color:#8b5e3c; color:white;\">"
                + "        <th style=\"padding:10px; text-align:left; min-width:120px;\">Tabla</th>"
                + "        <th style=\"padding:10px; text-align:left;\">Comando</th>"
                + "      </tr>"
                // Roles
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Roles</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[roles];<br>"
                + "          LIST[roles:id,nombre,descripcion];<br>"
                + "          INSERT[roles:nombre,descripcion];<br>"
                + "          UPDATE[roles:id=number,nombre,descripcion];<br>"
                + "          SHOW[roles:id=number];<br>"
                + "          DELETE[roles:id=number];"
                + "        </td>"
                + "      </tr>"
                // Users
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Usuario</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[users];<br>"
                + "          LIST[users:id,ci,nombres,apellidos,email,password,estado,rol_id];<br>"
                + "          INSERT[users:ci,nombres,apellidos,email,password,estado,rol_id];<br>"
                + "          UPDATE[users:id=number,ci,nombres,apellidos,email,password,estado,rol_id];<br>"
                + "          SHOW[users:id=number];<br>"
                + "          DELETE[users:id=number];"
                + "        </td>"
                + "      </tr>"
                // Categorías
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Categorías</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[categorias];<br>"
                + "          LIST[categorias:id,nombre,descripcion];<br>"
                + "          INSERT[categorias:nombre,descripcion];<br>"
                + "          UPDATE[categorias:id=number,nombre,descripcion];<br>"
                + "          SHOW[categorias:id=number];<br>"
                + "          DELETE[categorias:id=number];"
                + "        </td>"
                + "      </tr>"
                // Métodos de Pago
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Métodos de Pago</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[metodospago];<br>"
                + "          LIST[metodospago:id,nombre,descripcion];<br>"
                + "          INSERT[metodospago:nombre,descripcion];<br>"
                + "          UPDATE[metodospago:id=number,nombre,descripcion];<br>"
                + "          SHOW[metodospago:id=number];<br>"
                + "          DELETE[metodospago:id=number];"
                + "        </td>"
                + "      </tr>"
                // Tiendas
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Tiendas</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[tiendas];<br>"
                + "          LIST[tiendas:id,nombre,nit,telefono,ubicacion];<br>"
                + "          INSERT[tiendas:nombre,nit,telefono,ubicacion];<br>"
                + "          UPDATE[tiendas:id=number,nombre,nit,telefono,ubicacion];<br>"
                + "          SHOW[tiendas:id=number];<br>"
                + "          DELETE[tiendas:id=number];"
                + "        </td>"
                + "      </tr>"
                // Productos
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Productos</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[productos];<br>"
                + "          LIST[productos:id,nombre,descripcion,precio,stock,foto,estado,categoria_id,tienda_id];<br>"
                + "          INSERT[productos:nombre,descripcion,precio,stock,foto,estado,categoria_id,tienda_id];<br>"
                + "          UPDATE[productos:id=number,nombre,descripcion,precio,stock,foto,estado,categoria_id,tienda_id];<br>"
                + "          SHOW[productos:id=number];<br>"
                + "          DELETE[productos:id=number];"
                + "        </td>"
                + "      </tr>"
                // Pedidos
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Pedidos</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[pedidos];<br>"
                + "          LIST[pedidos:id,fecha,hora,total,user_id,tienda_id];<br>"
                + "          INSERT[pedidos:fecha,hora,total,user_id,tienda_id];<br>"
                + "          UPDATE[pedidos:id=number,fecha,hora,total,user_id,tienda_id];<br>"
                + "          SHOW[pedidos:id=number];<br>"
                + "          DELETE[pedidos:id=number];"
                + "        </td>"
                + "      </tr>"
                // Detalle Pedidos
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Detalle de Pedido</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[detallepedidos];<br>"
                + "          LIST[detallepedidos:id,cantidad,subtotal,pedido_id,producto_id];<br>"
                + "          INSERT[detallepedidos:cantidad,subtotal,pedido_id,producto_id];<br>"
                + "          UPDATE[detallepedidos:id=number,cantidad,subtotal,pedido_id,producto_id];<br>"
                + "          SHOW[detallepedidos:id=number];<br>"
                + "          DELETE[detallepedidos:id=number];"
                + "        </td>"
                + "      </tr>"
                // Envios
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Envíos</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[envios];<br>"
                + "          LIST[envios:id,direccion,ciudad,codigo_postal,pedido_id];<br>"
                + "          INSERT[envios:direccion,ciudad,codigo_postal,pedido_id];<br>"
                + "          UPDATE[envios:id=number,direccion,ciudad,codigo_postal,pedido_id];<br>"
                + "          SHOW[envios:id=number];<br>"
                + "          DELETE[envios:id=number];"
                + "        </td>"
                + "      </tr>"
                // Pagos
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Pagos</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[pagos];<br>"
                + "          LIST[pagos:id,fecha,hora,monto,tipo_pago,pedido_id];<br>"
                + "          INSERT[pagos:fecha,hora,monto,tipo_pago,pedido_id];<br>"
                + "          UPDATE[pagos:id=number,fecha,hora,monto,tipo_pago,pedido_id];<br>"
                + "          SHOW[pagos:id=number];<br>"
                + "          DELETE[pagos:id=number];"
                + "        </td>"
                + "      </tr>"
                // Detalle Pagos
                + "      <tr style=\"background-color:#f6ede3;\">"
                + "        <td style=\"padding:10px;\">Gestionar Detalles de Pago</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[detallepagos];<br>"
                + "          LIST[detallepagos:id,fecha,hora,monto,saldo,pago_id];<br>"
                + "          INSERT[detallepagos:fecha,hora,monto,saldo,pago_id];<br>"
                + "          UPDATE[detallepagos:id=number,fecha,hora,monto,saldo,pago_id];<br>"
                + "          SHOW[detallepagos:id=number];<br>"
                + "          DELETE[detallepagos:id=number];"
                + "        </td>"
                + "      </tr>"
                // Compras
                + "      <tr style=\"background-color:#fff5eb;\">"
                + "        <td style=\"padding:10px;\">Gestionar Compras</td>"
                + "        <td style=\"padding:10px; font-size:14px;\">"
                + "          LIST[compras];<br>"
                + "          LIST[compras:id,fecha,hora,total,detalle_pago_id,user_id,metodo_pago_id];<br>"
                + "          INSERT[compras:fecha,hora,total,detalle_pago_id,user_id,metodo_pago_id];<br>"
                + "          UPDATE[compras:id=number,fecha,hora,total,detalle_pago_id,user_id,metodo_pago_id];<br>"
                + "          SHOW[compras:id=number];<br>"
                + "          DELETE[compras:id=number];"
                + "        </td>"
                + "      </tr>"
                + "    </table>"
                + "  </div>"
                + "</div>";
    }

    public String listarHTML(String title, String[][] dato, String list, String listAtr, String insert, String update, String show, String delete) {
        String listar = ""
                + "<div style=\"font-family: Arial, sans-serif; background-color: #f7f3ef; color: #4b3b2f; padding: 20px;\">"
                + "  <div style=\"text-align: center; margin-bottom: 20px;\">"
                + "    <h1 style=\"color: #5a3e2b; font-size: 24px; margin: 0; padding: 10px 0;\">" + title + "</h1>"
                + "  </div>"
                + "  <div style=\"text-align: center; margin-bottom: 25px;\">"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + list + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Listar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + listAtr + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Listar por atributo</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + insert + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Insertar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + update + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Actualizar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + show + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Mostrar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + delete + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Eliminar</a>"
                + "  </div>"
                + "  <div style=\"overflow-x:auto;\">"
                + "    <table style=\"width:100%; border-collapse: collapse; border: 1px solid #d6c3b8;\">"
                + "      <thead>"
                + "        <tr style=\"background-color: #8b5e3c; color: #fff8f0;\">";

        // Encabezados
        for (int j = 0; j < dato[0].length; j++) {
            listar += "<th style=\"padding: 10px; border: 1px solid #d6c3b8; text-align: left; font-size: 14px;\">" + dato[0][j] + "</th>";
        }

        listar += "        </tr>"
                + "      </thead>"
                + "      <tbody>";

        // Filas con color alternado
        for (int i = 1; i < dato.length; i++) {
            String bgColor = (i % 2 == 0) ? "#f0e7e1" : "#ffffff";
            listar += "        <tr style=\"background-color: " + bgColor + "; color: #4b3b2f;\">";
            for (int j = 0; j < dato[i].length; j++) {
                listar += "<td style=\"padding: 10px; border: 1px solid #d6c3b8; font-size: 14px;\">" + dato[i][j] + "</td>";
            }
            listar += "        </tr>";
        }

        listar += "      </tbody>"
                + "    </table>"
                + "  </div>"
                + "</div>";

        return listar;
    }

    public String HTMLReportesEstadistica(String ventas, String clientes, String[][] dato) {
        String base64Image = "";
        if (dato != null) {
            // Crear el dataset
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            // Crear un HashMap para almacenar los totales por producto
            HashMap<String, Integer> totalPorProducto = new HashMap<>();

            // Llenar el HashMap con los datos existentes
            for (int i = 1; i < dato.length; i++) {
                totalPorProducto.put(dato[i][0], Integer.valueOf(dato[i][1]));
            }

            // Agregar los datos al dataset
            for (Map.Entry<String, Integer> entry : totalPorProducto.entrySet()) {
                dataset.addValue(entry.getValue(), "Ventas", entry.getKey());
            }

            // Crear el gráfico
            JFreeChart barChart = ChartFactory.createBarChart(
                    "Ventas por Producto",
                    "Producto",
                    "Ventas",
                    dataset
            );

            // Guardar el gráfico como imagen en un ByteArrayOutputStream
            int width = 640;
            int height = 480;
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            try {
                ChartUtils.writeChartAsPNG(baos, barChart, width, height);
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Codificar la imagen en Base64
            base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());
        }

        // Crear el contenido HTML
        String listar
                = "<!DOCTYPE html>\n"
                + "<html lang=\"es\">\n"
                + "<head>\n"
                + "    <meta charset=\"UTF-8\">\n"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n"
                + "    <title>ARTE EN MADERA</title>\n"
                + "    <style>\n"
                + "        body {\n"
                + "            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n"
                + "            background-color: #f7f3ef;\n"
                + "            color: #4b3b2f;\n"
                + "            margin: 0;\n"
                + "            padding: 0;\n"
                + "        }\n"
                + "        .header {\n"
                + "            text-align: center;\n"
                + "            padding: 30px 10px;\n"
                + "        }\n"
                + "        .header h1 {\n"
                + "            font-size: 32px;\n"
                + "            margin: 0;\n"
                + "            color: #6e4b34;\n"
                + "        }\n"
                + "        .header h3 {\n"
                + "            font-size: 20px;\n"
                + "            margin: 5px 0 0 0;\n"
                + "            color: #8b5e3c;\n"
                + "        }\n"
                + "        .buttons {\n"
                + "            text-align: center;\n"
                + "            padding: 20px;\n"
                + "        }\n"
                + "        .buttons a {\n"
                + "            display: inline-block;\n"
                + "            margin: 10px;\n"
                + "            padding: 12px 25px;\n"
                + "            font-size: 16px;\n"
                + "            color: #ffffff;\n"
                + "            background-color: #8b5e3c;\n"
                + "            border-radius: 12px;\n"
                + "            text-decoration: none;\n"
                + "            transition: all 0.3s ease;\n"
                + "        }\n"
                + "        .buttons a:hover {\n"
                + "            background-color: #a0663a;\n"
                + "            transform: scale(1.05);\n"
                + "        }\n"
                + "        .chart-container {\n"
                + "            text-align: center;\n"
                + "            margin-top: 20px;\n"
                + "        }\n"
                + "        .chart-container img {\n"
                + "            width: 90%;\n"
                + "            max-width: 600px;\n"
                + "            height: auto;\n"
                + "            border-radius: 10px;\n"
                + "            box-shadow: 0 4px 8px rgba(0,0,0,0.1);\n"
                + "        }\n"
                + "    </style>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <div class='header'>\n"
                + "        <h1>ARTE EN MADERA</h1>\n"
                + "        <h3>Reportes y Estadísticas</h3>\n"
                + "    </div>\n"
                + "    <div class='buttons'>\n"
                + "        <a href='mailto:grupo06sc@tecnoweb.org.bo?" + ventas + "'>VENTAS</a>\n"
                + "        <a href='mailto:grupo06sc@tecnoweb.org.bo?" + clientes + "'>CLIENTES FRECUENTES</a>\n"
                + "    </div>\n";

        if (dato != null) {
            listar += "    <div class='chart-container'>\n"
                    + "        <img src='data:image/png;base64," + base64Image + "' alt='Gráfico de Ventas por Producto'>\n"
                    + "    </div>\n";
        }

        listar += "</body>\n"
                + "</html>";

        return listar;
    }

    public String HTMLReportesClientes(String ventas, String clientes, String[][] dato) {
        String base64Image = "";

        if (dato != null) {
            // Crear el dataset
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            // Crear un HashMap para almacenar los totales por cliente
            HashMap<String, Integer> totalPorCliente = new HashMap<>();

            // Llenar el HashMap con los datos existentes
            for (int i = 1; i < dato.length; i++) {
                totalPorCliente.put(dato[i][0], Integer.valueOf(dato[i][1]));
            }

            // Agregar los datos al dataset
            for (Map.Entry<String, Integer> entry : totalPorCliente.entrySet()) {
                dataset.addValue(entry.getValue(), "Clientes Frecuentes", entry.getKey());
            }

            // Crear el gráfico
            JFreeChart barChart = ChartFactory.createBarChart(
                    "Clientes Frecuentes",
                    "Cliente",
                    "Compras",
                    dataset
            );

            // Guardar el gráfico como imagen en un ByteArrayOutputStream
            int width = 640;
            int height = 480;
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            try {
                ChartUtils.writeChartAsPNG(baos, barChart, width, height);
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Codificar la imagen en Base64
            base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());
        }

        // Crear el contenido HTML
        String listar
                = "<!DOCTYPE html>\n"
                + "<html lang=\"es\">\n"
                + "<head>\n"
                + "    <meta charset=\"UTF-8\">\n"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n"
                + "    <title>ARTE EN MADERA</title>\n"
                + "    <style>\n"
                + "        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f7f3ef; color: #4b3b2f; margin: 0; padding: 0; }\n"
                + "        .header { text-align: center; padding: 30px 10px; }\n"
                + "        .header h1 { font-size: 32px; margin: 0; color: #6e4b34; }\n"
                + "        .header h3 { font-size: 20px; margin: 5px 0 0 0; color: #8b5e3c; }\n"
                + "        .buttons { text-align: center; padding: 20px; }\n"
                + "        .buttons a { display: inline-block; margin: 10px; padding: 12px 25px; font-size: 16px; color: #ffffff; background-color: #8b5e3c; border-radius: 12px; text-decoration: none; transition: all 0.3s ease; }\n"
                + "        .buttons a:hover { background-color: #a0663a; transform: scale(1.05); }\n"
                + "        .chart-container { text-align: center; margin-top: 20px; }\n"
                + "        .chart-container img { width: 90%; max-width: 600px; height: auto; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }\n"
                + "    </style>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <div class='header'>\n"
                + "        <h1>ARTE EN MADERA</h1>\n"
                + "        <h3>Reportes y Estadísticas</h3>\n"
                + "    </div>\n"
                + "    <div class='buttons'>\n"
                + "        <a href='mailto:grupo06sc@tecnoweb.org.bo?" + ventas + "'>VENTAS</a>\n"
                + "        <a href='mailto:grupo06sc@tecnoweb.org.bo?" + clientes + "'>CLIENTES FRECUENTES</a>\n"
                + "    </div>\n";

        if (dato != null) {
            listar += "    <div class='chart-container'>\n"
                    + "        <img src='data:image/png;base64," + base64Image + "' alt='Gráfico de Clientes Frecuentes'>\n"
                    + "    </div>\n";
        }

        listar += "</body>\n</html>";

        return listar;
    }

    @Override
    public void run() {
        Lexer sintaxis = new Lexer();
        CommandDTO comando = sintaxis.analizarMensaje(this.mensajeEmisor.getAsunto());
        UserPresentation userPresentation = new UserPresentation();
        FichaPresentation fichaPresentation = new FichaPresentation();
        String tabla = "";
        String htmlContent;
//ROLES
        String listRole = "subject=LIST[roles];&body=Listar roles";
        String listAtrRole = "subject=LIST[roles:id,nombre,descripcion];&body=Listar rol por Atributo";
        String insertRole = "subject=INSERT[roles:nombre=string,descripcion=string];&body=Insertar rol";
        String updateRole = "subject=UPDATE[roles:id=int,nombre=string,descripcion=string];&body=Actualizar rol";
        String showRole = "subject=SHOW[citas:id=number];&body=Mostrar rol";
        String deleteRole = "subject=DELETE[roles:id=number];&body=Eliminar rol";

//CATEGORIAS
        String listCategoria = "subject=LIST[categorias];&body=Listar categorias";
        String listAtrCategoria = "subject=LIST[categorias:id,nombre,descripcion];&body=Listar categoria por Atributo";
        String insertCategoria = "subject=INSERT[categorias:nombre=string,descripcion=string];&body=Insertar categoria";
        String updateCategoria = "subject=UPDATE[categorias:id=int,nombre=string,descripcion=string];&body=Actualizar categoria";
        String showCategoria = "subject=SHOW[categorias:id=number];&body=Mostrar categoria";
        String deleteCategoria = "subject=DELETE[categorias:id=number];&body=Eliminar categoria";

//TIENDAS
        String listTienda = "subject=LIST[tiendas];&body=Listar tiendas";
        String listAtrTienda = "subject=LIST[tiendas:id,nombre,nit,telefono,ubicacion];&body=Listar tienda por Atributo";
        String insertTienda = "subject=INSERT[tiendas:nombre=string,nit=number o 0,telefono=number,ubicacion=string];&body=Insertar tienda";
        String updateTienda = "subject=UPDATE[tiendas:id=int,nombre=string,nit=number o 0,telefono=number,ubicacion=string];&body=Actualizar tienda";
        String showTienda = "subject=SHOW[tiendas:id=number];&body=Mostrar tienda";
        String deleteTienda = "subject=DELETE[tiendas:id=number];&body=Eliminar tienda";

//PRODUCTOS
        String listProducto = "subject=LIST[productos];&body=Listar productos";
        String listAtrProducto = "subject=LIST[productos:id,nombre,descripcion,precio,stock,foto,estado,categoria_id,tienda_id];&body=Listar producto por Atributo";
        String insertProducto = "subject=INSERT[productos:nombre=string,descripcion=string,precio=number,stock=number,foto=string o null,estado=boolean,categoria_id=number,tienda_id=number];&body=Insertar producto";
        String updateProducto = "subject=UPDATE[productos:id=number,nombre=string,descripcion=string,precio=number,stock=number,foto=string o null,estado=boolean,categoria_id=number,tienda_id=number];&body=Actualizar producto";
        String showProducto = "subject=SHOW[productos:id=number];&body=Mostrar producto";
        String deleteProducto = "subject=DELETE[productos:id=number];&body=Eliminar producto";

//METODOS DE PAGO
        String listMetodoPago = "subject=LIST[metodospago];&body=Listar metodos de pago";
        String listAtrMetodoPago = "subject=LIST[metodospago:id,nombre,descripcion];&body=Listar metodo de pago por Atributo";
        String insertMetodoPago = "subject=INSERT[metodospago:nombre=string,descripcion=string];&body=Insertar metodo de pago";
        String updateMetodoPago = "subject=UPDATE[metodospago:id=int,nombre=string,descripcion=string];&body=Actualizar metodo de pago";
        String showMetodoPago = "subject=SHOW[metodospago:id=number];&body=Mostrar metodo de pago";
        String deleteMetodoPago = "subject=DELETE[metodospago:id=number];&body=Eliminar metodo de pago";

//PEDIDOS
        String listPedido = "subject=LIST[pedidos];&body=Listar pedidos";
        String listAtrPedido = "subject=LIST[pedidos:id,fecha,hora,total,user_id,tienda_id];&body=Listar pedido por Atributo";
        String insertPedido = "subject=INSERT[pedidos:fecha=string 16-11-2025,hora=string 10:00,total=number,user_id=number,tienda_id=number];&body=Insertar pedido";
        String updatePedido = "subject=UPDATE[pedidos:id=int,fecha=string 16-11-2025,hora=string 10:00,total=number,user_id=number,tienda_id=number];&body=Actualizar pedido";
        String showPedido = "subject=SHOW[pedidos:id=number];&body=Mostrar pedido";
        String deletePedido = "subject=DELETE[pedidos:id=number];&body=Eliminar pedido";

//DETALLE PEDIDOS
        String listDetallePedido = "subject=LIST[detallepedidos];&body=Listar detalle de pedidos";
        String listAtrDetallePedido = "subject=LIST[detallepedidos:id,cantidad,subtotal,pedido_id,producto_id];&body=Listar detalle de pedido por Atributo";
        String insertDetallePedido = "subject=INSERT[detallepedidos:cantidad=number,subtotal=number cant * precio,pedido_id=number,producto_id=number];&body=Insertar detalle de pedido";
        String updateDetallePedido = "subject=UPDATE[detallepedidos:id=int,cantidad=number,subtotal=number cant * precio,pedido_id=number,producto_id=number];&body=Actualizar detalle de pedido";
        String showDetallePedido = "subject=SHOW[detallepedidos:id=number];&body=Mostrar detalle de pedido";
        String deleteDetallePedido = "subject=DELETE[detallepedidos:id=number];&body=Eliminar detalle de pedido";

//ENVIOS
        String listEnvio = "subject=LIST[envios];&body=Listar envios";
        String listAtrEnvio = "subject=LIST[envios:id,direccion,ciudad,estado,codigo_postal,pedido_id];&body=Listar envio por Atributo";
        String insertEnvio = "subject=INSERT[envios:direccion=string,ciudad=string,estado=PREPARANDO O ENVIADO, EN_CAMINO,codigo_postal=number,pedido_id=number];&body=Insertar envio";
        String updateEnvio = "subject=UPDATE[envios:id=int,direccion=string,ciudad=string,estado=PREPARANDO O ENVIADO, EN_CAMINO,codigo_postal=number,pedido_id=number];&body=Actualizar envio";
        String showEnvio = "subject=SHOW[envios:id=number];&body=Mostrar envio";
        String deleteEnvio = "subject=DELETE[envios:id=number];&body=Eliminar envio";

//PAGOS
        String listPago = "subject=LIST[pagos];&body=Listar pagos";
        String listAtrPago = "subject=LIST[pagos:id,fecha,hora,monto,tipo_pago,pedido_id];&body=Listar pago por Atributo";
        String insertPago = "subject=INSERT[pagos:fecha=string 06-11-2025,hora=string 10:00,monto=number,tipo_pago=string CONTADO o CREDITO,pedido_id=number];&body=Insertar pago";
        String updatePago = "subject=UPDATE[pagos:id=int,fecha=string 06-11-2025,hora=string 10:00,monto=number,tipo_pago=string CONTADO o CREDITO,pedido_id=number];&body=Actualizar pago";
        String showPago = "subject=SHOW[pagos:id=number];&body=Mostrar pago";
        String deletePago = "subject=DELETE[pagos:id=number];&body=Eliminar pago";

//DETALLE PAGOS
        String listDetallePago = "subject=LIST[detallepagos];&body=Listar detalles de pago";
        String listAtrDetallePago = "subject=LIST[detallepagos:id,fecha,hora,monto,saldo,pago_id];&body=Listar detalle pago por Atributo";
        String insertDetallePago = "subject=INSERT[detallepagos:fecha=string 16-11-2025,hora=string 10:00,monto=number,saldo=number,pago_id=number];&body=Insertar detalle pago";
        String updateDetallePago = "subject=UPDATE[detallepagos:id=int,fecha=string 16-11-2025,hora=string 10:00,monto=number,saldo=number,pago_id=number];&body=Actualizar detalle pago";
        String showDetallePago = "subject=SHOW[detallepagos:id=number];&body=Mostrar detalle pago";
        String deleteDetallePago = "subject=DELETE[detallepagos:id=number];&body=Eliminar detalle pago";

//COMPRAS
        String listCompra = "subject=LIST[compras];&body=Listar compras";
        String listAtrCompra = "subject=LIST[compras:id,fecha,hora,total,detalle_pago_id,user_id,metodo_pago_id];&body=Listar compra por Atributo";
        String insertCompra = "subject=INSERT[compras:fecha=string 16-11-2025,hora=string 10:00,total=number,detalle_pago_id=number,user_id=number,metodo_pago_id=number];&body=Insertar compra";
        String updateCompra = "subject=UPDATE[compras:id=int,fecha=string 16-11-2025,hora=string 10:00,total=number,detalle_pago_id=number,user_id=number,metodo_pago_id=number];&body=Actualizar compra";
        String showCompra = "subject=SHOW[compras:id=number];&body=Mostrar compra";
        String deleteCompra = "subject=DELETE[compras:id=number];&body=Eliminar compra";

        //REPORTES Y ESTDISTICAS
        //Reporte de Ventas por Producto
        String ventasReport = "subject=LIST[ventasreporte];&body=Reporte Ventas por Producto";

        // Reporte de Clientes Frecuentes
        String clientesReport = "subject=LIST[clientesreporte];&body=Reporte Clientes Frecuentes";

        System.out.println("Comando: " + comando.getCommand());
        System.out.println(comando.getParameters());
        //user
        String updateUser = "subject=UPDATE[users:id=number,ci=string,name=string,lastname=string,fecha_nacimiento=date,foto=string,direccion=string,gender=string,celular=string,email=string,password=string,nit=string,razon_social=string];&body=Actualizar usuario";

        switch (comando.getCommand()) {
            case "START"://Empezar, mandar la vista de los casos de uso del sistema
                System.out.println("Mostrar opciones de inicio");
                this.clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), "Empezando...", startHTML());
                break;
            case "HELP"://Enviar la vista con los comandos
                System.out.println("Mostrar help");
                this.clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), mensajeEmisor.getAsunto(), helpHTML());
                break;
            case "ATENTIONS"://Enviar la vista con los comandos
                System.out.println("Mostrar atentions");
                this.clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), mensajeEmisor.getAsunto(), HTMLReportesEstadistica(ventasReport, clientesReport, null));
                break;
            case "LIST":
                tabla = comando.getNameTable();
                if (comando.getParameters().length == 1) {//Si es un list sin atributos, realizar un all de la tabla
                    switch (tabla) {//Verificamos que tabla vamos a Listar de la base de datos
                        case "users":
                            response = userService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de usuarios
                                htmlContent = userPresentation.listarUserHTML(response.getTitle(), response.getData());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "roles":
                            response = roleService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de roles
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "categorias":
                            response = categoriaService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "tiendas":
                            response = tiendaService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de horarios
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "productos":
                            response = productoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de gestiones
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "metodospago":
                            response = metodoPagoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de estudiantes
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "pedidos":
                            response = pedidoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de credenciales
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "detallepedidos":
                            response = detallePedidoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de credenciales
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "envios":
                            response = envioService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de ingresos
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "pagos":
                            response = pagoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salidas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "detallepagos":
                            response = detallePagoService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de asistencias
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "compras":
                            response = compraService.all();
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de asistencias
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "ventasreporte":
                            System.out.println("Generando reporte de ventas por producto...");
                            String[][] dato = detallePedidoService.ventasPorProducto();

                            if (dato != null && dato.length > 1) { // hay datos para mostrar
                                htmlContent = HTMLReportesEstadistica(ventasReport, clientesReport, dato);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), mensajeEmisor.getAsunto(), htmlContent);
                            } else {
                                htmlContent = errorHTML("No hay datos disponibles para el reporte de ventas.");
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), "Error en Reporte de Ventas", htmlContent);
                            }
                            break;

                        case "clientesreporte":
                            System.out.println("Generando reporte de clientes frecuentes...");
                            String[][] datoClientes = pedidoService.clientesFrecuentes();

                            if (datoClientes != null && datoClientes.length > 1) { // hay datos para mostrar
                                htmlContent = HTMLReportesEstadistica(ventasReport, clientesReport, datoClientes);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), mensajeEmisor.getAsunto(), htmlContent);
                            } else {
                                htmlContent = errorHTML("No hay datos disponibles para el reporte de clientes frecuentes.");
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), "Error en Reporte de Clientes Frecuentes", htmlContent);
                            }
                            break;

                    }
                } else {//Si es un list con atributos, realizar un select con los atributos 
                    switch (tabla) {//Verificamos que tabla vamos a Listar de la base de datos
                        case "users":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = userService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de usuarios
                                htmlContent = userPresentation.listarUserHTML(response.getTitle(), response.getData());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "roles":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = roleService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de roles
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "categorias":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = categoriaService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "tiendas":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = tiendaService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de horarios
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "productos":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = productoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de gestiones
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "metodospago":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = metodoPagoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de estudiantes
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "pedidos":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = pedidoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de credenciales
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "detallepedidos":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = detallePedidoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de credenciales
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "envios":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = envioService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de ingresos
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "pagos":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = pagoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salidas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "detallepagos":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = detallePagoService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salidas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                        case "compras":
                            System.out.println("getAttributesName: " + comando.getAttributesName().length);
                            response = compraService.listAtr(comando.getAttributesName(), comando.getAttributesNameToString());
                            if (response.getError() == null) {//Enviar por SMTP una vista con la lista de salidas
                                htmlContent = listarHTML(response.getTitle(), response.getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                            } else {//Enviar una vista de error
                                htmlContent = errorHTML(response.getError());
                                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                            }
                            break;
                    }
                }
                break;
            case "INSERT":
                tabla = comando.getNameTable();
                switch (tabla) {
                    case "users":
                        response = userService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = userPresentation.listarUserHTML(response.getTitle(), response.getData());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "roles":
                        response = roleService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "categorias":
                        response = categoriaService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "tiendas":
                        response = tiendaService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "productos":
                        response = productoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "metodospago":
                        response = metodoPagoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pedidos":
                        response = pedidoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "detallepedidos":
                        response = detallePedidoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "envios":
                        response = envioService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pagos":
                        response = pagoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "detallepagos":
                        response = detallePagoService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "compras":
                        response = compraService.create(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                }
                break;
            case "UPDATE":
                tabla = comando.getNameTable();
                switch (tabla) {
                    case "users":
                        response = userService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            response = userService.all();
                            htmlContent = userPresentation.listarUserHTML(response.getTitle(), response.getData());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "roles":
                        response = roleService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "categorias":
                        response = categoriaService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "tiendas":
                        response = tiendaService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "productos":
                        response = productoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "metodospago":
                        response = metodoPagoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pedidos":
                        response = pedidoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "detallepedidos":
                        response = detallePedidoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "envios":
                        response = envioService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pagos":
                        response = pagoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "detallepagos":
                        response = detallePagoService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "compras":
                        response = compraService.update(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                }
                break;
            case "SHOW":
                tabla = comando.getNameTable();
                switch (tabla) {
                    case "users":
                        response = userService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = userPresentation.listarUserHTML(response.getTitle(), response.getData());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "roles":
                        response = roleService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "categorias":
                        response = categoriaService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "tiendas":
                        response = tiendaService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "productos":
                        response = productoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "metodospago":
                        response = metodoPagoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pedidos":
                        response = pedidoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "detallepedidos":
                        response = detallePedidoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "envios":
                        response = envioService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pagos":
                        response = pagoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "detallepagos":
                        response = detallePagoService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "compras":
                        response = compraService.find(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), response.getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                }
                break;
            case "DELETE":
                tabla = comando.getNameTable();
                switch (tabla) {
                    case "users":
                        response = userService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = userPresentation.listarUserHTML(response.getTitle(), userService.all().getData());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "roles":
                        response = roleService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), roleService.all().getData(), listRole, listAtrRole, insertRole, updateRole, showRole, deleteRole);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "categorias":
                        response = categoriaService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), categoriaService.all().getData(), listCategoria, listAtrCategoria, insertCategoria, updateCategoria, showCategoria, deleteCategoria);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "tiendas":
                        response = tiendaService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), tiendaService.all().getData(), listTienda, listAtrTienda, insertTienda, updateTienda, showTienda, deleteTienda);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "productos":
                        response = productoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), productoService.all().getData(), listProducto, listAtrProducto, insertProducto, updateProducto, showProducto, deleteProducto);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "metodospago":
                        response = metodoPagoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), metodoPagoService.all().getData(), listMetodoPago, listAtrMetodoPago, insertMetodoPago, updateMetodoPago, showMetodoPago, deleteMetodoPago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pedidos":
                        response = pedidoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), pedidoService.all().getData(), listPedido, listAtrPedido, insertPedido, updatePedido, showPedido, deletePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;
                    case "detallepedidos":
                        response = detallePedidoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), detallePedidoService.all().getData(), listDetallePedido, listAtrDetallePedido, insertDetallePedido, updateDetallePedido, showDetallePedido, deleteDetallePedido);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "envios":
                        response = envioService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), envioService.all().getData(), listEnvio, listAtrEnvio, insertEnvio, updateEnvio, showEnvio, deleteEnvio);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "pagos":
                        response = pagoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), pagoService.all().getData(), listPago, listAtrPago, insertPago, updatePago, showPago, deletePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "detallepagos":
                        response = detallePagoService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), detallePagoService.all().getData(), listDetallePago, listAtrDetallePago, insertDetallePago, updateDetallePago, showDetallePago, deleteDetallePago);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                    case "compras":
                        response = compraService.delete(comando.getAttributesValue());
                        System.out.println(response.getTitle());
                        if (response.getError() == null) {
                            htmlContent = listarHTML(response.getTitle(), compraService.all().getData(), listCompra, listAtrCompra, insertCompra, updateCompra, showCompra, deleteCompra);
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);//ENVIANDO RESPUESTA
                        } else {
                            htmlContent = errorHTML(response.getError());
                            clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), response.getTitle(), htmlContent);
                        }
                        break;

                }
                break;
            default:
                htmlContent = errorHTML("Error sintaxis no válida");
                clientSMTP.enviarCorreo(mensajeEmisor.getCorreo(), "Error", htmlContent);
        }
        System.out.println("FIN DEL HILO");
    }
}
