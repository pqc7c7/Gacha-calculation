const express = require('express');
const bodyParser = require("body-parser");

const app = express();
const PORT = 8080;
const HOST = '0.0.0.0';

app.use(bodyParser.json());
app.use(express.static('pages')); // 用于服务前端静态网页

app.post('/generate-text', async (req, res) => {
  try {
    const apiKey = 'AIzaSyBnQDnQCSqpHyrA8leSVMe_kxMMgXwE9yM';
    const apiUrl = `https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=${apiKey}`;
    const question = req.body.text;

    const response = await fetch(apiUrl, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        contents: [{ parts: [{ text: question }] }]
      })
    });

    const data = await response.json();
    res.send(data);
  } catch (error) {
    console.error(error);
    res.status(500).send('Error making API request');
  }
});

app.listen(PORT, HOST, () => {
  console.log('up and running');
});
