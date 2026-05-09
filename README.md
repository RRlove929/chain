
## Basic Asset Transfer 

This sample implements the basic asset transfer scenario, illustrating the use of the Java Contract SDKs to provide a 
smart contract as a service.  

To run this chaincode contract locally on a development network, see: 

- [Debugging chaincode as a service](../../test-network-k8s/docs/CHAINCODE_AS_A_SERVICE.md) (Kube test network)
- [End-to-end with the test-network](../../test-network/CHAINCODE_AS_A_SERVICE_TUTORIAL.md#end-to-end-with-the-the-test-network) (Docker compose)

```shell
./network.sh cc query -c mychannel -ccn common -ccqc '{"Args":["Ping"]}'
./network.sh cc invoke -c mychannel -ccn common -ccic '{"Args":["AddAsset","asset1","desc","iptype","image","tom"]}'
./network.sh cc invoke -c mychannel -ccn common -ccic '{"Args":["TransferAsset","asset-78f0b06cc1c5512699257f744086e38dce28fa9f1a46353c253ab669bc197ccf","tom","lily","15"]}'

```
