const https = require('https');
const fs = require('fs');
const path = require('path');

const GITHUB_TOKEN = process.argv[2];
const OWNER = 'rupared';
const REPO = 'onlinevoting';

if (!GITHUB_TOKEN) {
    console.error('Usage: node push_to_github.js <your-github-token>');
    process.exit(1);
}

const EXCLUDE = ['.git', 'target', 'node_modules', '.classpath', '.project', '.settings', '.vscode', 'PROGRAM_OUTPUT.txt', 'mysql_error.log', 'error.txt', 'error.log', 'compile_test.log', 'online-voting-system.zip'];

function getAllFiles(dir, baseDir = dir) {
    const results = [];
    for (const item of fs.readdirSync(dir)) {
        if (EXCLUDE.includes(item)) continue;
        const fullPath = path.join(dir, item);
        const stat = fs.statSync(fullPath);
        if (stat.isDirectory()) {
            results.push(...getAllFiles(fullPath, baseDir));
        } else {
            results.push(fullPath);
        }
    }
    return results;
}

function githubApiRequest(method, path, body) {
    return new Promise((resolve, reject) => {
        const data = body ? JSON.stringify(body) : null;
        const options = {
            hostname: 'api.github.com',
            path: path,
            method: method,
            headers: {
                'Authorization': `token ${GITHUB_TOKEN}`,
                'Accept': 'application/vnd.github.v3+json',
                'User-Agent': 'node-push-script',
                'Content-Type': 'application/json',
            }
        };
        if (data) options.headers['Content-Length'] = Buffer.byteLength(data);
        
        const req = https.request(options, (res) => {
            let responseBody = '';
            res.on('data', (chunk) => responseBody += chunk);
            res.on('end', () => {
                try { resolve({ status: res.statusCode, body: JSON.parse(responseBody) }); }
                catch (e) { resolve({ status: res.statusCode, body: responseBody }); }
            });
        });
        req.on('error', reject);
        if (data) req.write(data);
        req.end();
    });
}

async function pushFiles() {
    const projectDir = __dirname;
    const files = getAllFiles(projectDir);
    
    console.log(`Found ${files.length} files to upload...`);
    console.log('Uploading to https://github.com/rupared/onlinevoting...\n');

    let success = 0;
    let failed = 0;

    for (const filePath of files) {
        const relativePath = path.relative(projectDir, filePath).replace(/\\/g, '/');
        const content = fs.readFileSync(filePath);
        const base64Content = content.toString('base64');

        // Check if file exists first
        const existingFile = await githubApiRequest('GET', `/repos/${OWNER}/${REPO}/contents/${relativePath}`);
        
        const body = {
            message: `Upload: ${relativePath}`,
            content: base64Content,
        };

        if (existingFile.status === 200 && existingFile.body.sha) {
            body.sha = existingFile.body.sha; // needed to update existing file
        }

        const result = await githubApiRequest('PUT', `/repos/${OWNER}/${REPO}/contents/${relativePath}`, body);
        
        if (result.status === 200 || result.status === 201) {
            console.log(`✅ Uploaded: ${relativePath}`);
            success++;
        } else {
            console.log(`❌ Failed:   ${relativePath} (${result.status})`);
            failed++;
        }
    }

    console.log(`\n=====================================`);
    console.log(`✅ Uploaded: ${success} files`);
    console.log(`❌ Failed:   ${failed} files`);
    console.log(`\nView your project at: https://github.com/${OWNER}/${REPO}`);
}

pushFiles().catch(console.error);
