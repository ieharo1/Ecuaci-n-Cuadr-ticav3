# 📅 N8N AGENDAMIENTO - Recordatorio de Citas

Proyecto de automatización n8n para recordatorios de citas médicas desarrollado por **Isaac Esteban Haro Torres**.

---

## 📝 Descripción

Flujo de n8n que extrae citas próximas de Google Calendar, formatea mensajes de recordatorio y los envía a los pacientes por Telegram. Guarda el registro de recordatorios enviados en Google Sheets.

---

## ✨ Características

- Trigger programable (cada hora configurable)
- Extracción de citas de Google Calendar
- Envío de recordatorios por Telegram
- Guardado de historial en Google Sheets
- Completamente dockerizado con ngrok

---

## 🛠️ Stack Tecnológico

- n8n v2.6.1
- Docker
- Google Calendar API
- Telegram Bot API
- Google Sheets

---

## 🚀 Uso

### 1. Configurar credenciales

El archivo `.env` ya está configurado. Asegúrate de tener:

- **Google Calendar**: Credentials → New → Google Calendar OAuth2
- **Telegram**: Credentials → New → Telegram API → Bot Token
- **Google Sheets**: Credentials → New → Google Sheets OAuth2

### 2. Levantar contenedor

```bash
docker-compose up -d
```

### 3. Acceder a n8n

- URL de ngrok: https://unpersuadable-joleen-ashen.ngrok-free.dev/
- Usuario: admin
- Contraseña: 12345

### 4. Importar flujo

1. En la UI de n8n, hacer clic en "Import from File"
2. Seleccionar el archivo `workflow.json`
3. Configurar las credenciales en n8n

---

## ⚙️ Configuración

### Cambiar frecuencia de verificación

En el nodo "Trigger Programado", modificar el intervalo (default: cada 1 hora).

### Ajustar ventana de tiempo

En el nodo "Obtener Próximas Citas", configurar:
- **Start**: Citas que comienzan en las próximas X horas
- **End**: Ventana de tiempo a verificar

---

## 📁 Estructura del proyecto

```
N8N AGENDAMIENTO CITAS GOOGLE CALENDAR/
├── workflow.json      # Flujo de n8n
├── docker-compose.yml # Configuración Docker
├── .env               # Variables de entorno
└── README.md          # Este archivo
```

---

## 👨‍💻 Desarrollado por Isaac Esteban Haro Torres

**Ingeniero en Sistemas · Full Stack · Automatización · Data**

- 📧 Email: zackharo1@gmail.com
- 📱 WhatsApp: 098805517
- 💻 GitHub: https://github.com/ieharo1
- 🌐 Portafolio: https://ieharo1.github.io/portafolio-isaac.haro/

---

© 2026 Isaac Esteban Haro Torres - Todos los derechos reservados.
