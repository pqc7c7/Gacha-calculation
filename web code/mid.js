const express = require('Express')
const app = express()


app.use((req, res, next) => {
	req.time = Date.now()
	next()
})

app.get('/', (req, res) => {
	res.send('hello' + req.time)
})

app.listen(8080, () => {
	console.log('server start')
})