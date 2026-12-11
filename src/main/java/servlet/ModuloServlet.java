package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;
import java.lang.reflect.*;
import java.time.LocalDateTime;

@WebServlet("/modulos")
public class ModuloServlet extends HttpServlet {
 private Connection db() throws Exception {
  Class<?> c=Class.forName("conexion.ConexionBD");
  for(Method m:c.getDeclaredMethods()) {
   if(Connection.class.isAssignableFrom(m.getReturnType()) && m.getParameterCount()==0) {
    m.setAccessible(true);
    Object o=Modifier.isStatic(m.getModifiers())?null:c.getDeclaredConstructor().newInstance();
    return (Connection)m.invoke(o);
   }
  }
  throw new Exception("No se encontró el método de conexión de ConexionBD.");
 }
 private String h(Object x) {
  if(x==null)return "";
  return x.toString().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;");
 }
 private int uid(HttpServletRequest r) {
  Object x=r.getSession().getAttribute("usuarioId");
  return x instanceof Number?((Number)x).intValue():Integer.parseInt(x.toString());
 }
 private String rol(HttpServletRequest r) {
  Object x=r.getSession().getAttribute("usuarioTipo");
  return x==null?"":x.toString();
 }
 private void inicio(HttpServletRequest r,HttpServletResponse s,PrintWriter o,String titulo)throws Exception {
  String panel="Medico".equalsIgnoreCase(rol(r))?"medico.jsp":"panel-paciente.jsp";
  String token=(String)r.getSession().getAttribute("modToken");
  if(token==null){token=java.util.UUID.randomUUID().toString();r.getSession().setAttribute("modToken",token);}
  s.setContentType("text/html;charset=UTF-8");
  o.println("<!doctype html><html lang='es'><meta charset='UTF-8'><meta name='viewport' content='width=device-width,initial-scale=1'><title>COMFEY</title><style>body{font-family:Arial;background:#f3f6f5;margin:0;color:#24332d}header{background:#176b55;color:white;padding:18px}main{max-width:850px;margin:20px auto;padding:16px}section{background:white;padding:18px;margin:14px 0;border-radius:12px}a,button{background:#176b55;color:white;padding:10px 13px;border:0;border-radius:7px;text-decoration:none;display:inline-block;margin:4px}input,textarea{box-sizing:border-box;width:100%;padding:10px;margin:6px 0;border:1px solid #bbb;border-radius:6px}label{display:block;margin-top:10px}small{color:#52645b}.nav{display:flex;flex-wrap:wrap;gap:5px}</style><header><h2>COMFEY · "+h(titulo)+"</h2><div class='nav'><a href='modulos?v=perfil'>Mi perfil</a><a href='modulos?v=salud'>Información de salud</a><a href='modulos?v=contactos'>Emergencia</a><a href='modulos?v=citas'>Citas médicas</a><a href='modulos?v=pacientes'>Mis pacientes</a><a href='modulos?v=observaciones'>Información clínica</a><a href='modulos?v=notificaciones'>Notificaciones</a><a href='modulos?v=resumen'>Resumen</a><a href='"+panel+"'>Panel</a></div></header><main>");
  r.getSession().setAttribute("modToken",token);
 }
 private void fin(PrintWriter o){o.println("<p><a href='javascript:history.back()'>Volver</a></p></main></html>");}
 private void form(PrintWriter o,String action,String token) {
  o.println("<form method='post'><input type='hidden' name='a' value='"+h(action)+"'><input type='hidden' name='token' value='"+h(token)+"'>");
 }
 private String token(HttpServletRequest r){return h(r.getSession().getAttribute("modToken"));}
 private void paciente(HttpServletRequest r,PrintWriter o,String v)throws Exception {
  int id=uid(r);
  try(Connection c=db()) {
   if(v.equals("perfil")) {
    o.println("<section><h3>Mi perfil</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT NOMBRE,CORREO FROM USUARIOS WHERE ID=?")) {
     p.setInt(1,id);try(ResultSet z=p.executeQuery()){if(z.next()){
      form(o,"perfil",token(r));
      o.println("<label>Nombre</label><input name='nombre' required maxlength='100' value='"+h(z.getString(1))+"'><label>Correo</label><input type='email' name='correo' required maxlength='150' value='"+h(z.getString(2))+"'><button>Guardar cambios</button></form>");
     }}
    }o.println("</section>");
   } else if(v.equals("salud")) {
    o.println("<section><h3>Información de salud</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT TIPO_SANGRE,ALERGIAS,CONDICIONES_RELEVANTES,MEDICAMENTOS_REGISTRADOS FROM DATOS_SALUD WHERE ID_PACIENTE=?")){
     p.setInt(1,id);try(ResultSet z=p.executeQuery()){
      String[] a={"","","",""};if(z.next())for(int i=0;i<4;i++)a[i]=z.getString(i+1);
      form(o,"salud",token(r));
      String[] n={"Tipo de sangre","Alergias registradas","Condiciones relevantes","Medicamentos registrados"};
      String[] k={"sangre","alergias","condiciones","medicamentos"};
      for(int i=0;i<4;i++)o.println("<label>"+n[i]+"</label><textarea name='"+k[i]+"' maxlength='1000'>"+h(a[i])+"</textarea>");
      o.println("<button>Guardar información</button></form><small>Registra información proporcionada por ti o por un profesional. COMFEY no realiza diagnósticos.</small>");
     }
    }o.println("</section>");
   } else if(v.equals("contactos")) {
    o.println("<section><h3>Contactos de emergencia</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT ID,NOMBRE,TELEFONO,PARENTESCO FROM CONTACTOS_EMERGENCIA WHERE ID_PACIENTE=?")){
     p.setInt(1,id);try(ResultSet z=p.executeQuery()){while(z.next())o.println("<p><b>"+h(z.getString(2))+"</b> · "+h(z.getString(3))+" · "+h(z.getString(4))+"</p>");}
    }
    form(o,"contacto",token(r));o.println("<label>Nombre</label><input name='nombre' required maxlength='100'><label>Teléfono</label><input name='telefono' required maxlength='30'><label>Parentesco</label><input name='parentesco' maxlength='50'><button>Agregar contacto</button></form></section>");
   } else if(v.equals("citas")) {
    o.println("<section><h3>Solicitar cita médica</h3>");
    form(o,"cita",token(r));o.println("<label>Fecha y hora</label><input type='datetime-local' name='fecha' required><label>Motivo de la cita</label><textarea name='motivo' required maxlength='500'></textarea><label><input style='width:auto' type='checkbox' name='autorizacion' value='si' required> Autorizo que el profesional asignado consulte la información necesaria para esta cita.</label><button>Solicitar cita</button></form></section><section><h3>Mis citas</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT ID,FECHA_HORA,MOTIVO,ESTADO FROM CITAS WHERE ID_PACIENTE=? ORDER BY FECHA_HORA DESC")){
     p.setInt(1,id);try(ResultSet z=p.executeQuery()){while(z.next())o.println("<p><b>Cita #"+z.getInt(1)+"</b> · "+h(z.getString(2))+" · "+h(z.getString(3))+" · <b>"+h(z.getString(4))+"</b></p>");}
    }o.println("</section>");
   } else o.println("<section>Selecciona un módulo desde el menú.</section>");
  }
 }
 private void medico(HttpServletRequest r,PrintWriter o,String v)throws Exception {
  int id=uid(r);
  try(Connection c=db()) {
   if(v.equals("pacientes")||v.equals("observaciones")) {
    o.println("<section><h3>"+(v.equals("pacientes")?"Mis pacientes":"Información clínica y seguimiento")+"</h3>");
    String sql="SELECT C.ID,C.FECHA_HORA,C.MOTIVO,C.ESTADO,U.NOMBRE,U.ID FROM CITAS C JOIN USUARIOS U ON U.ID=C.ID_PACIENTE WHERE C.ID_MEDICO=? AND C.AUTORIZACION_PACIENTE=TRUE ORDER BY C.FECHA_HORA DESC";
    try(PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,id);try(ResultSet z=p.executeQuery()){while(z.next()){
     o.println("<article><b>"+h(z.getString(5))+"</b> · Cita #"+z.getInt(1)+" · "+h(z.getString(2))+" · "+h(z.getString(3))+" · "+h(z.getString(4)));
     if(v.equals("observaciones")){
      form(o,"observacion",token(r));o.println("<input type='hidden' name='cita' value='"+z.getInt(1)+"'><label>Observación clínica</label><textarea name='observacion' required maxlength='2000'></textarea><button>Guardar observación</button></form>");
     }o.println("</article><hr>");
    }}}
    if(v.equals("pacientes")) {
    o.println("</section><section><h3>Citas autorizadas sin profesional asignado</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT C.ID,C.FECHA_HORA,C.MOTIVO,U.NOMBRE FROM CITAS C JOIN USUARIOS U ON U.ID=C.ID_PACIENTE WHERE C.ID_MEDICO IS NULL AND C.AUTORIZACION_PACIENTE=TRUE AND C.ESTADO='Pendiente' ORDER BY C.FECHA_HORA")){try(ResultSet z=p.executeQuery()){while(z.next()){
     o.println("<p>"+h(z.getString(4))+" · "+h(z.getString(2))+" · "+h(z.getString(3)));
     form(o,"asignar",token(r));o.println("<input type='hidden' name='cita' value='"+z.getInt(1)+"'><button>Asignarme esta cita</button></form></p>");
    }}}
    o.println("</section>");
    }
   } else if(v.equals("seguimiento")) {
    o.println("<section><h3>Seguimiento médico</h3><p>Historial de citas autorizadas asignadas a tu perfil.</p>");
    try(PreparedStatement p=c.prepareStatement("SELECT C.FECHA_HORA,C.MOTIVO,C.ESTADO,U.NOMBRE FROM CITAS C JOIN USUARIOS U ON U.ID=C.ID_PACIENTE WHERE C.ID_MEDICO=? AND C.AUTORIZACION_PACIENTE=TRUE ORDER BY C.FECHA_HORA DESC")){
     p.setInt(1,id);try(ResultSet z=p.executeQuery()){boolean hay=false;
      while(z.next()){hay=true;o.println("<article><b>"+h(z.getString(4))+"</b><p>Fecha: "+h(z.getString(1))+"</p><p>Motivo: "+h(z.getString(2))+"</p><p>Estado: "+h(z.getString(3))+"</p></article><hr>");}
      if(!hay)o.println("<p>No hay seguimientos registrados.</p>");
     }}
    o.println("</section>");
   } else if(v.equals("notificaciones")) {
    o.println("<section><h3>Notificaciones</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT ID,TITULO,MENSAJE,FECHA_CREACION,LEIDA FROM NOTIFICACIONES WHERE ID_USUARIO=? ORDER BY FECHA_CREACION DESC")){p.setInt(1,id);try(ResultSet z=p.executeQuery()){while(z.next()){
     o.println("<p><b>"+h(z.getString(2))+"</b> · "+h(z.getString(3))+" · "+h(z.getString(4))+" · "+(z.getBoolean(5)?"Leída":"Nueva")+"</p>");
     if(!z.getBoolean(5)){form(o,"leerNotificacion",token(r));o.println("<input type='hidden' name='notificacion' value='"+z.getInt(1)+"'><button>Marcar como leída</button></form>");}
    }}}
    o.println("</section>");
   } else if(v.equals("resumen")) {
    o.println("<section><h3>Resumen profesional</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM CITAS WHERE ID_MEDICO=? AND AUTORIZACION_PACIENTE=TRUE")){p.setInt(1,id);try(ResultSet z=p.executeQuery()){z.next();o.println("<p>Citas asignadas: <b>"+z.getInt(1)+"</b></p>");}}
    try(PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM OBSERVACIONES_MEDICAS WHERE ID_MEDICO=?")){p.setInt(1,id);try(ResultSet z=p.executeQuery()){z.next();o.println("<p>Observaciones registradas: <b>"+z.getInt(1)+"</b></p>");}}
    o.println("</section>");
   } else if(v.equals("consultas")) {
    o.println("<section><h3>Consultas realizadas</h3>");
    try(PreparedStatement p=c.prepareStatement("SELECT O.FECHA_CREACION,O.OBSERVACION,C.FECHA_HORA,C.MOTIVO,U.NOMBRE FROM OBSERVACIONES_MEDICAS O JOIN CITAS C ON C.ID=O.ID_CITA JOIN USUARIOS U ON U.ID=C.ID_PACIENTE WHERE O.ID_MEDICO=? AND C.ID_MEDICO=? AND C.AUTORIZACION_PACIENTE=TRUE ORDER BY O.FECHA_CREACION DESC")) {
     p.setInt(1,id); p.setInt(2,id);
     try(ResultSet z=p.executeQuery()) {
      boolean hay=false;
      while(z.next()) { hay=true; o.println("<article><b>"+h(z.getString(5))+"</b><p>Cita: "+h(z.getString(3))+" · "+h(z.getString(4))+"</p><p>Observación: "+h(z.getString(2))+"</p><small>Registro: "+h(z.getString(1))+"</small></article><hr>"); }
      if(!hay)o.println("<p>Aún no hay consultas registradas.</p>");
     }
    }
    o.println("</section>");
   } else o.println("<section>Selecciona un módulo desde el menú.</section>");
  }
 }
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException {
  HttpSession se=r.getSession(false);
  if(se==null||se.getAttribute("usuarioId")==null){s.sendRedirect("login.jsp");return;}
  String role=rol(r),v=r.getParameter("v");if(v==null)v="perfil";
  boolean doc=role.equalsIgnoreCase("Medico");
  if(!doc&&!role.equalsIgnoreCase("Paciente")){s.sendError(403);return;}
  PrintWriter o=s.getWriter();
  try{
   inicio(r,s,o,doc?"Panel médico":"Panel del paciente");
   if(doc)medico(r,o,v);else paciente(r,o,v);
   fin(o);
  }catch(Exception e){s.setStatus(500);o.println("<section>Error al cargar el módulo: "+h(e.getMessage())+"</section>");fin(o);}
 }
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException {
  HttpSession se=r.getSession(false);
  if(se==null||se.getAttribute("usuarioId")==null){s.sendError(401);return;}
  String role=rol(r),a=r.getParameter("a"),t=r.getParameter("token");
  if(t==null||!t.equals(se.getAttribute("modToken"))){s.sendError(403);return;}
  int id=uid(r);boolean doc=role.equalsIgnoreCase("Medico");
  try(Connection c=db()){
   if("perfil".equals(a)&&!doc){
    try(PreparedStatement p=c.prepareStatement("UPDATE USUARIOS SET NOMBRE=?,CORREO=? WHERE ID=?")){p.setString(1,r.getParameter("nombre").trim());p.setString(2,r.getParameter("correo").trim());p.setInt(3,id);p.executeUpdate();}
   }else if("salud".equals(a)&&!doc){
    try(PreparedStatement p=c.prepareStatement("MERGE INTO DATOS_SALUD (ID_PACIENTE,TIPO_SANGRE,ALERGIAS,CONDICIONES_RELEVANTES,MEDICAMENTOS_REGISTRADOS,FECHA_ACTUALIZACION) KEY(ID_PACIENTE) VALUES(?,?,?,?,?,CURRENT_TIMESTAMP)")){
     p.setInt(1,id);p.setString(2,r.getParameter("sangre"));p.setString(3,r.getParameter("alergias"));p.setString(4,r.getParameter("condiciones"));p.setString(5,r.getParameter("medicamentos"));p.executeUpdate();}
   }else if("contacto".equals(a)&&!doc){
    try(PreparedStatement p=c.prepareStatement("INSERT INTO CONTACTOS_EMERGENCIA(ID_PACIENTE,NOMBRE,TELEFONO,PARENTESCO) VALUES(?,?,?,?)")){p.setInt(1,id);p.setString(2,r.getParameter("nombre"));p.setString(3,r.getParameter("telefono"));p.setString(4,r.getParameter("parentesco"));p.executeUpdate();}
   }else if("cita".equals(a)&&!doc){
    if(!"si".equals(r.getParameter("autorizacion")))throw new Exception("Debes autorizar el acceso necesario para esta cita.");
    LocalDateTime f=LocalDateTime.parse(r.getParameter("fecha"));
    try(PreparedStatement p=c.prepareStatement("INSERT INTO CITAS(ID_PACIENTE,FECHA_HORA,MOTIVO,ESTADO,AUTORIZACION_PACIENTE) VALUES(?,?,?,'Pendiente',TRUE)")){p.setInt(1,id);p.setTimestamp(2,Timestamp.valueOf(f));p.setString(3,r.getParameter("motivo"));p.executeUpdate();}
   }else if("asignar".equals(a)&&doc){
    try(PreparedStatement p=c.prepareStatement("UPDATE CITAS SET ID_MEDICO=? WHERE ID=? AND ID_MEDICO IS NULL AND AUTORIZACION_PACIENTE=TRUE AND ESTADO='Pendiente'")){p.setInt(1,id);p.setInt(2,Integer.parseInt(r.getParameter("cita")));if(p.executeUpdate()!=1)throw new Exception("La cita ya fue asignada o no está disponible.");}
    try(PreparedStatement n=c.prepareStatement("INSERT INTO NOTIFICACIONES(ID_USUARIO,TITULO,MENSAJE) VALUES(?,?,?)")){n.setInt(1,id);n.setString(2,"Cita asignada");n.setString(3,"Se te ha asignado una cita autorizada.");n.executeUpdate();}
   }else if("observacion".equals(a)&&doc){
    int cita=Integer.parseInt(r.getParameter("cita"));
    try(PreparedStatement p=c.prepareStatement("INSERT INTO OBSERVACIONES_MEDICAS(ID_CITA,ID_MEDICO,OBSERVACION) SELECT ID,?,? FROM CITAS WHERE ID=? AND ID_MEDICO=? AND AUTORIZACION_PACIENTE=TRUE")){p.setInt(1,id);p.setString(2,r.getParameter("observacion"));p.setInt(3,cita);p.setInt(4,id);if(p.executeUpdate()!=1)throw new Exception("No tienes autorización para registrar en esta cita.");}
   }else if("leerNotificacion".equals(a)&&doc){try(PreparedStatement p=c.prepareStatement("UPDATE NOTIFICACIONES SET LEIDA=TRUE WHERE ID=? AND ID_USUARIO=?")){p.setInt(1,Integer.parseInt(r.getParameter("notificacion")));p.setInt(2,id);p.executeUpdate();}
   }else throw new Exception("Acción no permitida para este perfil.");
   s.sendRedirect("modulos?v="+("perfil".equals(a)?"perfil":"salud".equals(a)?"salud":"contacto".equals(a)?"contactos":"cita".equals(a)?"citas":"observacion".equals(a)?"observaciones":"leerNotificacion".equals(a)?"notificaciones":"pacientes"));
  }catch(Exception e){s.setContentType("text/html;charset=UTF-8");s.getWriter().println("<h3>No se pudo guardar: "+h(e.getMessage())+"</h3><a href='javascript:history.back()'>Volver</a>");}
 }
}
