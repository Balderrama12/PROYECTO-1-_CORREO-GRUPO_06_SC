/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo07sa.presentacion;

/**
 *
 * @author USER
 */
public class UserPresentation {

    private String listUser;
    private String listAtrUser;
    private String insertUser;
    private String updateUser;
    private String showUser;
    private String deleteUser;

    public UserPresentation() {
        listUser = "subject=LIST[users];&body=Listar usuario";
        listAtrUser = "subject=LIST[users:id,ci,nombres,apellidos,email,password,estado,rol_id];&body=Listar usuario por atributo";
        insertUser = "subject=INSERT[users:ci=string,nombres=string,apellidos=string,email=string,password=string,rol_id=number];&body=Insertar usuario";
        updateUser = "subject=UPDATE[users:id=number,ci=string,nombres=string,apellidos=string,email=string,password=string,estado=true,rol_id=number];&body=Actualizar usuario";
        showUser = "subject=SHOW[users:id=number];&body=Mostrar usuario";
        deleteUser = "subject=DELETE[users:id=number];&body=Eliminar usuario";
    }

    public String listarUserHTML(String title, String[][] dato) {
        String listar = ""
                + "<div style=\"font-family: Arial, sans-serif; background-color: #f7f3ef; color: #4b3b2f; padding: 20px;\">"
                + "  <div style=\"text-align: center; margin-bottom: 20px;\">"
                + "    <h1 style=\"color: #5a3e2b; font-size: 24px; margin: 0; padding: 10px 0;\">" + title + "</h1>"
                + "  </div>"
                + "  <div style=\"text-align: center; margin-bottom: 25px;\">"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + listUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Listar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + listAtrUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Listar por atributo</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + insertUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Insertar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + updateUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Actualizar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + showUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Mostrar</a>"
                + "    <a href=\"mailto:grupo06sc@tecnoweb.org.bo?" + deleteUser + "\" "
                + "       style=\"display: inline-block; background-color: #7b4b2a; color: #fff8f0; text-decoration: none; "
                + "              padding: 10px 20px; border-radius: 20px; font-size: 14px; margin: 5px;\">Eliminar</a>"
                + "  </div>"
                + "  <table style=\"width: 100%; border-collapse: collapse; border: 1px solid #d6c3b8;\">"
                + "    <thead>"
                + "      <tr style=\"background-color: #8b5e3c; color: #fff8f0;\">";

        for (int j = 0; j < dato[0].length; j++) {
            listar += "        <th style=\"padding: 10px; border: 1px solid #d6c3b8; text-align: left; font-size: 14px;\">" + dato[0][j] + "</th>";
        }

        listar += "      </tr>"
                + "    </thead>"
                + "    <tbody>";

        for (int i = 1; i < dato.length; i++) {
            String bgColor = (i % 2 == 0) ? "#f0e7e1" : "#ffffff";
            listar += "      <tr style=\"background-color: " + bgColor + "; color: #4b3b2f;\">";
            for (int j = 0; j < dato[i].length; j++) {
                listar += "        <td style=\"padding: 10px; border: 1px solid #d6c3b8; font-size: 14px;\">" + dato[i][j] + "</td>";
            }
            listar += "      </tr>";
        }

        listar += "    </tbody>"
                + "  </table>"
                + "</div>";

        return listar;
    }

}
