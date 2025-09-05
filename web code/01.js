const fs = require('fs')

fs.readFile('00.txt','utf-8',(err, dataStr) => {
	if(err) {
		console.log(err.message)
	}

	let l = dataStr.split(' ')

	for (var i = 0; i < l.length; i++) {
		l[i] = l[i].replace('=', ':')
	}

	const f = l.join('\r\n')

	fs.writeFile('00.txt',f,(err) => {
	if(err) {
		console.log(err.message)
	}
	})

	fs.readFile('00.txt','utf-8',(err, ndataStr) => {
		if(err) {
			console.log(err.message)
		}

		console.log(ndataStr)
	})

})

console.log(module)

