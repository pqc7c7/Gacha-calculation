var express = require('express')
var router = express.Router()

router.get('/', function(req, res) {
	res.send('Get user list')
})

router.post('/', function(req, res) {
	res.send('Add new user')
})


module.exports = router