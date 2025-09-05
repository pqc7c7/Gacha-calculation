const http = require('http');

const server = http.createServer((req, res) => {
  console.log(`Request received: ${req.method} ${req.url}`);

  let body = '';
  req.on('data', chunk => {
    body += chunk.toString();
  });

  req.on('end', () => {
    res.writeHead(200, { 'Content-Type': 'text/plain' });
    res.end(`Hello, you sent: ${body || 'no data'}`);
  });
});

server.listen(8080, () => {
  console.log('Server is listening on http://localhost:8080');
});
